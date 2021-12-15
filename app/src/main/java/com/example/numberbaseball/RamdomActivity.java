package com.example.numberbaseball;

import androidx.annotation.Nullable;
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
    private Button btn_ramdom;
    private Button btn_withFriend;

    private int count;




    // Intent Result & Request
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // 다시하기
        if (requestCode == 30 && resultCode == 51) {
            count = data.getIntExtra("count", 0);
            boolean ramdom = data.getBooleanExtra("ramdom", true);
            Intent intent = new Intent(RamdomActivity.this, PlayActivity.class);
            intent.putExtra("count", count);
            intent.putExtra("ramdom", ramdom);
            startActivityForResult(intent, 30);
            Log.i("selected", "ramdom? false");
            Log.v("MOVE", "Player -> SetNumber");

        }

        // 나가기
        else if (requestCode == 30 && (resultCode == 52 || resultCode == 42)) {
            Intent intent = new Intent(RamdomActivity.this, SettingActivity.class);
            setResult(32, intent);
            finish();
        }
    }




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_ramdom);

        /* 연결 */
        btn_back = (ImageButton) findViewById(R.id.btn_back);
        btn_ramdom = (Button) findViewById(R.id.btn_ramdom);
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


        /* btn_ramdom = PlayActivity */
        btn_ramdom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean request = true;
                Intent intent = new Intent(RamdomActivity.this, PlayActivity.class);
                intent.putExtra("count", count);
                intent.putExtra("ramdom", request);
                startActivityForResult(intent, 30);
                Log.i("selected", "ramdom? true");
                Log.v("MOVE", "Player -> Play");
            }
        });


        /* btn_ramdom = setNumberActivity */
        btn_withFriend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean request = false;
                Intent intent = new Intent(RamdomActivity.this, setNumberActivity.class);
                intent.putExtra("count", count);
                intent.putExtra("ramdom", request);
                startActivityForResult(intent, 30);
                Log.i("selected", "ramdom? false");
                Log.v("MOVE", "Player -> SetNumber");
            }
        });

    }
}