package com.example.numberbaseball;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;

public class RamdomActivity extends AppCompatActivity {

    private ImageButton btn_back;
    private Button btn_alone;
    private Button btn_withFriend;

    private int count;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_ramdom);

        /* 연결 */
        btn_back = (ImageButton) findViewById(R.id.btn_back);
        btn_alone = (Button) findViewById(R.id.btn_alone);
        btn_withFriend = (Button) findViewById(R.id.btn_withFriend);


        /* getIntent */
        Intent intent = getIntent();
        count = intent.getIntExtra("count", 0);


        /* btn_back = 현재 Activity 끄기 (SettingActivity로) */
        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                Log.v("MOVE", "(back) Player -> Setting");
            }
        });


        /* btn_alone = PlayActivity */
        btn_alone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean request = true;
                Intent intent = new Intent(RamdomActivity.this, PlayActivity.class);
                intent.putExtra("count", count);
                intent.putExtra("alone", request);
                startActivityForResult(intent, 70);
                finish();
                Log.i("selected", "alone? true");
                Log.v("MOVE", "Player -> Play");
            }
        });


        /* btn_alone = setNumberActivity */
        btn_withFriend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean request = false;
                Intent intent = new Intent(RamdomActivity.this, setNumberActivity.class);
                intent.putExtra("count", count);
                intent.putExtra("alone", request);
                startActivityForResult(intent, 75);
                finish();
                Log.i("selected", "alone? false");
                Log.v("MOVE", "Player -> SetNumber");
            }
        });

    }
}