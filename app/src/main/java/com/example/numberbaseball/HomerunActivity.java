package com.example.numberbaseball;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class HomerunActivity extends AppCompatActivity {

    private TextView tv_number_count;
    private TextView tv_question_count;
    private TextView tv_time_minute, tv_time_second;
    private Button btn_again;
    private Button btn_exit;
    private LinearLayout layout_minute;

    private int count;
    private boolean ramdom;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_homerun);

        /* 연결 */
        tv_number_count = (TextView) findViewById(R.id.tv_number_count);
        tv_question_count = (TextView) findViewById(R.id.tv_question_count);
        tv_time_minute = (TextView) findViewById(R.id.tv_time_minute);
        tv_time_second = (TextView) findViewById(R.id.tv_time_second);
        btn_again = (Button) findViewById(R.id.btn_again);
        btn_exit = (Button) findViewById(R.id.btn_exit);
        layout_minute = (LinearLayout) findViewById(R.id.layout_minute);


        /* 값 받아서 TextView 에 입력 */
        // 값 받기
        Intent intent = getIntent();
        count = intent.getIntExtra("count", 0);
        ramdom = intent.getBooleanExtra("ramdom", true);
        String str_question_count = intent.getStringExtra("count_question");
        String str_time_minute = intent.getStringExtra("time_minute");
        String str_time_second = intent.getStringExtra("time_second");
        // 값 입력
        tv_number_count.setText(Integer.toString(count));
        tv_question_count.setText(str_question_count);
        tv_time_second.setText(str_time_second);
        // minute
        if (str_time_minute.equals("0")){
            layout_minute.setVisibility(View.GONE);
        } else {
            layout_minute.setVisibility(View.VISIBLE);
            tv_time_minute.setText(str_time_minute);
        }



        /* btn_again = PlayActivity 다시 시작 */
        btn_again.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomerunActivity.this, PlayActivity.class);
                intent.putExtra("count", count);
                intent.putExtra("ramdom", ramdom);
                setResult(61, intent);
                finish();
            }
        });


        /* btn_exit = 종료, SettingActivity 로 */
        btn_exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomerunActivity.this, PlayActivity.class);
                intent.putExtra("ramdom", ramdom);
                setResult(62, intent);
                finish();
            }
        });
    }
}