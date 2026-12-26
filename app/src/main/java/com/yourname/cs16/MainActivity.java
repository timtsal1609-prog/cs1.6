package com.yourname.cs16;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import android.util.Log;
import java.io.File;

public class MainActivity extends Activity {
    static {
        try {
            System.loadLibrary("xash");
            Log.i("CS16", "libxash loaded");
        } catch (UnsatisfiedLinkError e) {
            Log.e("CS16", "Failed to load libxash", e);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView tv = new TextView(this);
        tv.setText("CS 1.6: engine loaded");
        setContentView(tv);

        File xashDir = new File(getFilesDir(), "xash");
        if (!xashDir.exists()) xashDir.mkdirs();
        Log.i("CS16", "xash dir: " + xashDir.getAbsolutePath());
    }
}
