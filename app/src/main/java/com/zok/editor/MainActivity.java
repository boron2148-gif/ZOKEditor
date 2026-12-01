
package com.zok.editor;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.BLACK);
        getWindow().setNavigationBarColor(Color.BLACK);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.BLACK);

        TextView title = new TextView(this);
        title.setText("ZOK EDITOR");
        title.setTextColor(Color.WHITE);
        title.setTextSize(22);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(
            -1, 65
        ));

        TextView preview = new TextView(this);
        preview.setText("VIDEO PREVIEW");
        preview.setTextColor(Color.GRAY);
        preview.setGravity(Gravity.CENTER);
        preview.setBackgroundColor(0xFF202020);

        root.addView(preview, new LinearLayout.LayoutParams(
            -1, 0, 3
        ));

        TextView timeline = new TextView(this);
        timeline.setText("TIMELINE  |  +");
        timeline.setTextColor(Color.WHITE);
        timeline.setGravity(Gravity.CENTER);
        timeline.setBackgroundColor(0xFF303030);

        root.addView(timeline, new LinearLayout.LayoutParams(
            -1, 150
        ));

        setContentView(root);
    }
}
