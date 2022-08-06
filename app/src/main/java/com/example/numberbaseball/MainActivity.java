package com.example.numberbaseball;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private long backKeyPressedTime = 0;
    private Toast toast;

    private ImageButton btn_idea;

    private Button btn_play;
    private Button btn_help;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_main);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        /* 연결 */
        btn_idea = (ImageButton) findViewById(R.id.btn_idea);
        btn_play = (Button) findViewById(R.id.btn_play);
        btn_help = (Button) findViewById(R.id.btn_help);



        /* btn_idea = idea 제보 요청 메시지 */
        btn_idea.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Dialog 생성
                AlertDialog.Builder dlg = new AlertDialog.Builder(MainActivity.this, android.R.style.Theme_DeviceDefault_Light_Dialog);
                dlg.setMessage("생겼으면 하는 기능이 있으면 스토어 리뷰에 남겨주세요\n최대한 빨리 업데이트 하겠습니다")
                        .setTitle("아이디어!");

                // 버튼 설정
                // "확인" 를 눌렀을 때
                dlg
                        .setNeutralButton("확인", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                            }
                        });

                // 보이기
                dlg.show();
            }
        });


        /* btn_play = SettingActivity로 */
        btn_play.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SettingActivity.class);
                startActivity(intent);
                Log.v("MOVE", "Main -> Setting");
            }
        });


        /* btn_help = HelpActivity로 */
        btn_help.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, HelpActivity.class);
                startActivity(intent);
                Log.v("MOVE", "Main -> Help");
            }
        });


    }


    /* 뒤로 가기 두 번 눌러 종료 */
    @Override
    public void onBackPressed() {
        // 첫 번째
        if (System.currentTimeMillis() > backKeyPressedTime + 2500) {
            backKeyPressedTime = System.currentTimeMillis();
            toast = Toast.makeText(this, "뒤로 가기 버튼을 한 번 더 누르시면 종료됩니다.", Toast.LENGTH_SHORT);
            toast.show();
            return;
        }
        // 두 번째
        if (System.currentTimeMillis() <= backKeyPressedTime + 2500) {

            finish();
            toast.cancel();
        }
    }


}