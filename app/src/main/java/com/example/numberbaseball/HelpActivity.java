package com.example.numberbaseball;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.TextView;

public class HelpActivity extends AppCompatActivity {

    private TextView tv;
    private ImageButton btn_back;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_help);

        tv = (TextView) findViewById(R.id.tv);
        btn_back = (ImageButton) findViewById(R.id.btn_back);



        String help = "숫자야구란 감춰진 n개의 숫자가 무엇인지 맞추는 게임입니다.\n" +
                "\n" +
                "1) n자리 숫자와 위치가 모두 맞아야 성공입니다.\n" +
                "2) 숫자는 0~9으로 구성되어 있으며, 각 숫자는 한 번씩만 사용 가능합니다\n" +
                "2-1) 0은 가장 앞자리 숫자기 될 수 없습니다\n" +
                "3) 숫자와 위치가 모두 맞으면 스트라이크(S), 숫자만 맞으면 볼(B) 입니다.\n" +
                "4) 숫자가 하나도 맞지 않을 경우 아웃(OUT) 으로 표시됩니다.\n" +
                " \n" +
                "예시) 감춰진 숫자가 1234(4자리) 일 때\n" +
                "- 1025 → 1S 1B (1이 S / 2가 B)\n" +
                "- 1243 → 2S 2B (1.2가 S / 3.4가 B)";


        tv.setText(help);


        /* btn_back = 뒤로가기 */
        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                Log.v("MOVE", "(back) Help -> Main");
            }

        });
    }
}