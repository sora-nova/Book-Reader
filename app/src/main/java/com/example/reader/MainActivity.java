package com.example.reader;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.*;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Scanner;

public class MainActivity extends AppCompatActivity {
    private ValueCallback<Uri[]> picker;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        WebView web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.setKeepScreenOn(true);
        web.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p) {
                if (picker != null) picker.onReceiveValue(null);
                picker = cb;
                startActivityForResult(p.createIntent(), 1);
                return true;
            }
        });
        FrameLayout box = new FrameLayout(this);
        box.setFitsSystemWindows(true);
        box.addView(web);
        setContentView(box);
        try (Scanner s = new Scanner(getAssets().open("book-reader.html"), "UTF-8")) {
            web.loadDataWithBaseURL("https://appassets.androidplatform.net/",
                    s.useDelimiter("\\A").next(), "text/html", "UTF-8", null);
        } catch (Exception e) {
            web.loadData("book-reader.html is missing from assets", "text/plain", "UTF-8");
        }
    }

    @Override
    protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (request == 1 && picker != null) {
            picker.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(result, data));
            picker = null;
        }
    }
}