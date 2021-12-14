package com.example.numberbaseball;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class setNumberActivity extends AppCompatActivity {

    private ImageButton btn_back;
    private EditText et_number;
    private Button enter;

    private int count;
    private boolean alone;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_set_number);

        /* 연결 */
        btn_back = (ImageButton) findViewById(R.id.btn_back);
        et_number = (EditText) findViewById(R.id.et_number);
        enter = (Button) findViewById(R.id.enter);


        /* getIntent */
        Intent intent = getIntent();
        count = intent.getIntExtra("count", 0);
        alone = intent.getBooleanExtra("alone", true);


        /* btn_back = 현재 Activity 끄기 (SettingActivity로) */
        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                Log.v("MOVE", "(back) setNumber -> Setting");
            }
        });


        /* enter = PlayActivity로 */
        enter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* 숫자 확인 */
                String number = et_number.getText().toString();
                ArrayList<String> numbers = new ArrayList<String>(Arrays.asList(number.split("")));

                String test = numbers.get(0);

                if (numbers.get(0) == " ") {
                    numbers.remove(0);
                }


                // 겹치는 숫자 확인 준비
                HashSet<String> hashSet = new HashSet<String>(numbers);

                // check
                Log.v("check", "check if correct number (player input)");
                Log.d("CheckInputtedNumber", "numbers.size: "+numbers.size());
                Log.d("CheckInputtedNumber", "numbers: "+numbers);
                CheckInputtedNumber:
                    // 갯수가 달라
                    if (numbers.size() != count) {
                        Toast.makeText(getApplicationContext(), "설정한 숫자 갯수와 같아야 합니다 (설정값: "+count+")", Toast.LENGTH_SHORT).show();
                        Log.d("InputtedNumber", "wrong number");
                        break CheckInputtedNumber;
                    }
                    // 첫 숫자가 0이야
                    else if (numbers.get(0) == "0") {
                        Toast.makeText(getApplicationContext(), "첫 숫자가 0이면 안 됩니다", Toast.LENGTH_SHORT).show();
                        Log.d("InputtedNumber", "0 in first place");
                        break CheckInputtedNumber;
                    }
                    // 겹치는 숫자가 있어
                    else if (numbers.size() > hashSet.size()) {
                        Toast.makeText(getApplicationContext(), "겹치는 숫자가 있으면 안 됩니다", Toast.LENGTH_SHORT).show();
                        Log.d("InputtedNumber", "have same number");
                        break CheckInputtedNumber;
                    }
                    // hashset 확인
                    else if (numbers.size() < hashSet.size()) {
                        Toast.makeText(getApplicationContext(), "ERROR: InputtedNumber: hashSet", Toast.LENGTH_SHORT).show();
                        Log.w("InputtedNumber", "error hashSet");
                        break CheckInputtedNumber;
                    }
                    else {
                        // intent
                        Intent intent = new Intent(setNumberActivity.this, PlayActivity.class);
                        intent.putExtra("count", count);
                        intent.putExtra("alone", alone);
                        intent.putExtra("setted_number", numbers);
                        startActivity(intent);
                        finish();
                        Log.v("MOVE", "setNumber -> Play");
                    }
            }
        });

    }

}