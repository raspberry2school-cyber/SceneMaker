package app.spritescene;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.webkit.*;
import java.io.IOException;
import java.io.OutputStream;

public class MainActivity extends Activity {
    private ValueCallback<Uri[]> picker;
    private byte[] pending;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        WebView web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.addJavascriptInterface(this, "AndroidFiles");
        web.setWebViewClient(new WebViewClient() {
            // The bundled page is served under a fixed https address, so storage and workers behave as on the web.
            @Override public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest r) {
                if (!"app.local".equals(r.getUrl().getHost())) return null;
                try { return new WebResourceResponse("text/html", "UTF-8", getAssets().open("index.html")); }
                catch (IOException e) { return null; }
            }
            @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
                return !"app.local".equals(r.getUrl().getHost());
            }
        });
        web.setWebChromeClient(new WebChromeClient() {
            @Override public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p) {
                if (picker != null) picker.onReceiveValue(null);
                picker = cb;
                Intent i = new Intent(Intent.ACTION_GET_CONTENT).setType("*/*").addCategory(Intent.CATEGORY_OPENABLE)
                        .putExtra(Intent.EXTRA_ALLOW_MULTIPLE, p.getMode() == FileChooserParams.MODE_OPEN_MULTIPLE);
                startActivityForResult(i, 1);
                return true;
            }
        });
        setContentView(web);
        web.loadUrl("https://app.local/index.html");
    }

    @JavascriptInterface public void save(final String name, final String mime, final String base64) {
        runOnUiThread(new Runnable() { public void run() {
            pending = Base64.decode(base64, Base64.DEFAULT);
            startActivityForResult(new Intent(Intent.ACTION_CREATE_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE)
                    .setType(mime).putExtra(Intent.EXTRA_TITLE, name), 2);
        }});
    }

    @Override protected void onActivityResult(int request, int result, Intent data) {
        if (request == 1 && picker != null) {
            Uri[] uris = null;
            if (result == RESULT_OK && data != null) {
                if (data.getClipData() != null) {
                    uris = new Uri[data.getClipData().getItemCount()];
                    for (int i = 0; i < uris.length; i++) uris[i] = data.getClipData().getItemAt(i).getUri();
                } else if (data.getData() != null) uris = new Uri[] { data.getData() };
            }
            picker.onReceiveValue(uris);
            picker = null;
        } else if (request == 2 && result == RESULT_OK && data != null && pending != null) {
            try (OutputStream out = getContentResolver().openOutputStream(data.getData())) { out.write(pending); }
            catch (IOException e) { android.widget.Toast.makeText(this, "Save failed", android.widget.Toast.LENGTH_LONG).show(); }
            pending = null;
        }
    }
}
