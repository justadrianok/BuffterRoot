package com.questmodding.root;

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

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(32, 32, 32, 32);
        layout.setBackgroundColor(Color.rgb(8, 10, 18));

        TextView title = new TextView(this);
        title.setText("QUEST MODDING");
        title.setTextColor(Color.rgb(45, 130, 255));
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, android.graphics.Typeface.BOLD);

        TextView subtitle = new TextView(this);
        subtitle.setText("Headset compatibility");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(18);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 28, 0, 12);

        TextView device = new TextView(this);
        device.setText(QuestDeviceProfile.displayName());
        device.setTextColor(Color.rgb(220, 230, 245));
        device.setTextSize(20);
        device.setGravity(Gravity.CENTER);

        TextView note = new TextView(this);
        note.setText("Device detection only. No firmware changes or root actions are performed.");
        note.setTextColor(Color.LTGRAY);
        note.setTextSize(13);
        note.setGravity(Gravity.CENTER);
        note.setPadding(12, 28, 12, 0);

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(device);
        layout.addView(note);
        setContentView(layout);
    }
}
