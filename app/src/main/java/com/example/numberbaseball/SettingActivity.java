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

public class SettingActivity extends AppCompatActivity {

    private ImageButton btn_back;
    private Button btn_three;
    private Button btn_four;
    private Button btn_five;

    // Intent Result & Request
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // 다시하기
        if (requestCode == 10 && resultCode == 20) {
            int count = data.getIntExtra("count", 0);

            Intent intent = new Intent(SettingActivity.this, PlayActivity.class);
            intent.putExtra("count", count);
            startActivityForResult(intent, 10);
        }

        // 나가기
        else if (requestCode == 10 && resultCode == 30) {

        }
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_setting);

        /* 연결 */
        btn_back = (ImageButton) findViewById(R.id.btn_back);
        btn_three = (Button) findViewById(R.id.btn_three);
        btn_four = (Button) findViewById(R.id.btn_four);
        btn_five = (Button) findViewById(R.id.btn_five);


        /* btn_back = 현재 Activity 끄기 (MainActivity로) */
        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                Log.v("MOVE", "(back) Setting -> Main");
            }
        });


        /* 버튼 클릭 이벤트 */
        btn_three.setOnClickListener(this::Button_onClick);
        btn_four.setOnClickListener(this::Button_onClick);
        btn_five.setOnClickListener(this::Button_onClick);

    }


    /* 버튼 클릭 이벤트 */
    public void Button_onClick(View view) {

        int count = 0;

        // count 설정
        switch (view.getId()) {
            case R.id.btn_three:
                count = 3;
                break;
            case R.id.btn_four:
                count = 4;
                break;
            case R.id.btn_five:
                count = 5;
                break;
        }

        // Intent
        Intent intent = new Intent(SettingActivity.this, RamdomActivity.class);
        intent.putExtra("count", count);
        startActivityForResult(intent, 10);
        Log.i("selected", "count: " + String.valueOf(count));
        Log.v("MOVE", "Setting -> Player");
    }


}