package com.example.numberbaseball;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.numberbaseball.Recycler.Adapter_corrects;
import com.example.numberbaseball.Recycler.Adapter_numbers;
import com.example.numberbaseball.Recycler.Adapter_playRecycler;
import com.example.numberbaseball.Recycler.Data_corrects;
import com.example.numberbaseball.Recycler.Data_playRecycler;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class PlayActivity extends AppCompatActivity implements Adapter_numbers.nRecyclerViewClickListener {

    // context
    private Context context;

    // toast
    private Toast toast;

    // getIntent
    private int count;
    private boolean random;
    private ArrayList<String> setted_number = new ArrayList<String>() ;

    private String count_question;
    private String time_minute;
    private String time_second;

    // Intent ( 플레이 화면 보기에서 돌아갈 때 )
    private Intent intent_return;
    private Boolean R_three = false;

    // buttons
    private ImageButton btn_close;
    private ImageButton btn_help;
    private Button btn_enter;
    private Button btn_again;
    private Button btn_exit;
    private Button btn_toHomerun;

    private TextView tv_show_corrects;

    // layouts
    private LinearLayout layout_input;
    private LinearLayout layout_toHomerun;

    // play RecyclerView
    private ArrayList<Data_playRecycler> list;
    private Adapter_playRecycler adapter_playRecycler;
    private RecyclerView rv_play;
    private LinearLayoutManager linearLayoutManager;

    // numbers RecyclerView
    private ArrayList<String> list_nb;
    private Adapter_numbers adapter_numbers;
    private RecyclerView rv_nb;
    private LinearLayoutManager linearLayoutManager_nb;

    private Adapter_numbers.Holder holder_nb;

    // corrects RecyclerView
    private ArrayList<Data_corrects> list_cr;
    private Adapter_corrects adapter_corrects;
    private RecyclerView rv_cr;
    private LinearLayoutManager linearLayoutManager_cr;

    private Adapter_corrects.Holder holder_cr;

    // timer
    private TextView timeView;
    private Thread timeThread = null;
    private Boolean isRunning = true;

    private int mSec = 0;
    private int sec = 0;
    private int min = 0;

    // correctNumbers
    private HashMap<String, Integer> correctsNumbers = new HashMap<String, Integer>();  // 순서 맞게
    private ArrayList<Integer> correctsNumbers_all = new ArrayList<Integer>();  // 걍 넣기

    // used, unused
    private List<Integer> used = new ArrayList<Integer>(Arrays.asList());
    private List<Integer> unused = new ArrayList<Integer>(Arrays.asList());





    // Intent Result & Request
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // 다시하기
        if ((requestCode == 50 || requestCode == 53 || requestCode == 51) && resultCode == 61) {
            // timeThread 종료
            timeThread.interrupt();

            int count = data.getIntExtra("count", 0);
            boolean random = data.getBooleanExtra("random", true);

            // 직접입력
            if (!random) {
                Intent intent = new Intent(PlayActivity.this, setNumberActivity.class);
                intent.putExtra("count", count);
                intent.putExtra("random", random);
                setResult(51, intent);
                finish();
            // 랜덤
            } else if (random) {
                Intent intent = new Intent(PlayActivity.this, RandomActivity.class);
                intent.putExtra("count", count);
                intent.putExtra("random", random);
                setResult(51, intent);
                finish();
            }
        }

        // 나가기
        else if ((requestCode == 50 || requestCode == 53 || requestCode == 52) && resultCode == 62) {
            // timeThread 종료
            timeThread.interrupt();

            boolean random = data.getBooleanExtra("random", true);
            Intent intent;
            if (random) {
                intent = new Intent(PlayActivity.this, setNumberActivity.class);
            } else {
                intent = new Intent(PlayActivity.this, RandomActivity.class);
            }

            setResult(52, intent);
            finish();
        }

        // 플레이 화면 보기
        else if ((requestCode == 50 || requestCode == 53) && resultCode == 63) {
            R_three = true;

            btn_close.setVisibility(View.GONE);
            btn_help.setVisibility(View.GONE);
            rv_cr.setVisibility(View.GONE);
            layout_input.setVisibility(View.GONE);

            layout_toHomerun.setVisibility(View.VISIBLE);

            // getIntent
            count = data.getIntExtra("count", 0);
            random = data.getBooleanExtra("random", true);
            count_question = data.getStringExtra("count_question");
            time_minute = data.getStringExtra("time_minute");
            time_second = data.getStringExtra("time_second");

            // Intent
            intent_return = new Intent(PlayActivity.this, HomerunActivity.class);
            intent_return.putExtra("count", count);
            intent_return.putExtra("random", random);
            intent_return.putExtra("count_question", count_question);
            intent_return.putExtra("time_minute", time_minute);
            intent_return.putExtra("time_second", time_second);
        }


    }





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_play);

        /* 연결 */
        btn_close = (ImageButton) findViewById(R.id.btn_close);
        btn_help = (ImageButton) findViewById(R.id.btn_help);
        btn_enter = (Button) findViewById(R.id.btn_enter);

        btn_again = (Button) findViewById(R.id.btn_again);
        btn_exit = (Button) findViewById(R.id.btn_exit);
        btn_toHomerun = (Button) findViewById(R.id.btn_toHomerun);

        timeView = (TextView) findViewById(R.id.timeView);

        layout_input = (LinearLayout) findViewById(R.id.layout_input);
        layout_toHomerun = (LinearLayout) findViewById(R.id.layout_toHomerun);


        /* getIntent */
        Intent gintent = getIntent();
        count = gintent.getIntExtra("count", 0);
        random = gintent.getBooleanExtra("random", true);
        setted_number = gintent.getStringArrayListExtra("setted_number");
        Log.d("variable", "setted_number: "+ setted_number);


        /* play RecyclerView */
        rv_play = findViewById(R.id.rv_play);
        linearLayoutManager = new LinearLayoutManager(this);
        rv_play.setLayoutManager(linearLayoutManager);

        list = new ArrayList<Data_playRecycler>();

        adapter_playRecycler = new Adapter_playRecycler(list);
        rv_play.setAdapter(adapter_playRecycler);


        /* Numbers RecyclerView */
        rv_nb = findViewById(R.id.rv_nb);
        linearLayoutManager_nb = new GridLayoutManager(this, 5);
        rv_nb.setLayoutManager(linearLayoutManager_nb);

        list_nb = new ArrayList<String>();

        adapter_numbers = new Adapter_numbers(list_nb);
        rv_nb.setAdapter(adapter_numbers);

        adapter_numbers.setOnClickListener(this::onNumberClickListener);  // 클릭 이벤트

        // item 추가
        for (int i=0; i<10; i++)
            if (i == 9) {
                list_nb.add("0");
            } else {
                list_nb.add(String.format("%d", i+1));
            }


        /* Corrects RecyclerView */
        rv_cr = findViewById(R.id.rv_cr);

        linearLayoutManager_cr = new GridLayoutManager(this, count);
        rv_cr.setLayoutManager(linearLayoutManager_cr);

        list_cr = new ArrayList<Data_corrects>();

        adapter_corrects = new Adapter_corrects(list_cr);
        rv_cr.setAdapter(adapter_corrects);

        adapter_corrects.setOnClickListener(this::onCorrectClickListener);  // 클릭 이벤트

        // item 추가
        for (int i=0; i<count; i++) {
            list_cr.add(new Data_corrects(""));
        }



        /* 숫자 추가 */
        for (int i=0; i<10; i++) {
            unused.add(i);
        }


        /* Toast */
        toast = Toast.makeText(getApplicationContext(), "Toast 오류 해결용", Toast.LENGTH_SHORT);
        toast.show();
        toast.cancel();


        /* 숫자 설정 = correctsNumbers_all[] = 걍 넣기, correctsNumbers[] = 순서 맞게 */

        if (random) {
            // 랜덤 숫자
            int[] candidate_numbers = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
            candidate_numbers = shuffle(candidate_numbers);

            int start = 0;

            if (candidate_numbers[0] == 0) {
                start = 1;
            } else {
                start = 0;
            }

            for (int i = start; i < count+start; i++) {
                correctsNumbers.put("number"+Integer.toString(i-start), candidate_numbers[i]);
                correctsNumbers_all.add(candidate_numbers[i]);
            }


        } else if (!random){
            for (int i = 0; i< count; i++) {
                correctsNumbers.put("number"+Integer.toString(i), Integer.valueOf(setted_number.get(i)));
                correctsNumbers_all.add(Integer.valueOf(setted_number.get(i)));
            }


        } else {
            Toast.makeText(getApplicationContext(), "random 찾을 수 없음(set numbers)", Toast.LENGTH_SHORT).show();
        }



        /* 타이머 시작 */
        timeThread = new Thread(new timeThread());
        timeThread.start();




        /* btn_enter = 결과 나오기 */
        btn_enter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                boolean filled_all = true;

                // corrects 가 다 채워지지 않았을 때
                for (int i = 0; i < list_cr.size(); i++) {
                    if (list_cr.get(i).getItem_correct().equals("")) {
                        Toast.makeText(getApplicationContext(), "빈 자리가 있습니다\n빈 자리를 채워주세요", Toast.LENGTH_SHORT).show();
                        filled_all = false;
                        break;
                    }
                }

                // corrects 가 다 채워졌을 때
                if (filled_all) {

                    // corrects text 값 가져오기
                    HashMap<String, Integer> correctEdit = new HashMap<String, Integer>();
                    String correctEdit_all = "";
                    for (int i = 0; i < list_cr.size(); i++) {
                        correctEdit.put("correct_"+Integer.toString(i), Integer.parseInt(list_cr.get(i).getItem_correct()));
                        correctEdit_all = correctEdit_all + list_cr.get(i).getItem_correct();
                    }


                    // corrects 값 삭제
                    for (int i = 0; i < list_cr.size(); i++) {
                        list_cr.get(i).setItem_correct("");
                        adapter_corrects.notifyDataSetChanged();
                    }



                    // used -> unused
                    used.clear();
                    unused.clear();
                    for (int i=0; i<10; i++) {
                        unused.add(i);
                    }



                    /* 값 비교 */
                    // 결과 변수 만들기
                    int strike = 0;
                    int ball = 0;
                    boolean homerun = false;



                    // strike, ball 갯수, homerun 인지 확인
                    for (int i = 0; i < count; i++) {
                        // strike
                        if (correctEdit.get("correct_"+Integer.toString(i)) == correctsNumbers.get("number"+Integer.toString(i))) {
                            strike = strike + 1;
                            // ball
                        } else if (correctsNumbers_all.contains(correctEdit.get("correct_"+Integer.toString(i)))) {
                            ball = ball + 1;
                        }
                    }

                    if (strike == count) {
                        homerun = true;
                    }


                    // RecyclerView 에 입력
                    if (!homerun) {
                        if (strike == 0 && ball == 0) {
                            list.add(new Data_playRecycler(correctEdit_all, "OUT"));
                        } else {
                            list.add(new Data_playRecycler(correctEdit_all, strike+"S "+ball+"B"));
                        }

                        adapter_playRecycler.notifyDataSetChanged();
                    }
                    else if (homerun){

                        // RecyclerView 에 입력
                        list.add(new Data_playRecycler(correctEdit_all, "HOMERUN"));
                        adapter_playRecycler.notifyDataSetChanged();

                        // timeThread 일시정지
                        isRunning = false;

                        // String 으로 변환
                        String count_question = Integer.toString(list.size());
                        String time_mSec = String.format("%02d", mSec);


                        // Intent
                        Intent intent = new Intent(PlayActivity.this, HomerunActivity.class);
                        intent.putExtra("code", 50);
                        intent.putExtra("count", count);
                        intent.putExtra("random", random);
                        intent.putExtra("count_question", count_question);
                        intent.putExtra("time_minute", Integer.toString(min));
                        intent.putExtra("time_second", Integer.toString(sec) +"."+ time_mSec);
                        startActivityForResult(intent, 50);


                    }
                    else {
                        Toast.makeText(getApplicationContext(), "이건 홈런도 뭣도 아녀 (error: results > recyclerview", Toast.LENGTH_LONG).show();
                    }


                }
            }
        });



        /* btn_close = GameCloseDialog(); */
        btn_close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                GameCloseDialog();
            }
        });



        /* btn_help = 도움말(숫자야구 규칙) Dialog 띄우기 */
        btn_help.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // 메시지 설정
                String help = "\n" +
                        "숫자야구란 감춰진 n개의 숫자가 무엇인지 맞추는 게임입니다.\n" +
                        "\n" +
                        "1) n자리 숫자와 위치가 모두 맞아야 성공입니다.\n" +
                        "2) 숫자는 0~9까지 구성되어 있으며, 각 숫자는 한번씩만 사용 가능합니다\n" +
                        "2-1) 가장 앞자리 숫자는 0이 될 수 없습니다\n" +
                        "3) 숫자와 자리의 위치가 맞으면 스트라이크(S), 숫자만 맞으면 볼(B) 입니다.\n" +
                        "4) 숫자가 하나도 맞지 않을 경우 아웃(OUT) 으로 표시됩니다.\n" +
                        " \n" +
                        "예시) 감춰진 숫자가 1234(4자리) 이라고 할 경우\n" +
                        "- a. 1025 => 1S 1B\n" +
                        "- b. 1243 => 2S 2B";

                // Dialog 생성
                AlertDialog.Builder dlg = new AlertDialog.Builder(PlayActivity.this, android.R.style.Theme_DeviceDefault_Light_Dialog);
                dlg.setMessage(help)
                        .setTitle("도움말 (숫자야구 규칙)");

                // 버튼 설정
                // "닫기" 를 눌렀을 때
                dlg.setNeutralButton("닫기", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                    }
                });

                // 보이기
                dlg.show();

            }
        });



        /* btn_again = HomerunActivity 로, 다시하기 */
        btn_again.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent_return.putExtra("code", 51);
                startActivityForResult(intent_return, 51);
            }
        });




        /* btn_exit = HomerunActivity 로, 나가기 */
        btn_exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent_return.putExtra("code", 52);
                startActivityForResult(intent_return, 52);
            }
        });




        /* btn_toHomerun = HomerunActivity 로 */
        btn_toHomerun.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent_return.putExtra("code", 53);
                startActivityForResult(intent_return, 53);
            }
        });




    }


    /* 숫자 버튼 클릭 이벤트 */
    @Override
    public void onNumberClickListener(int position) {
        Integer number = position + 1;
        if (number == 10) {
            number = 0;
        }


        // 사용 o
        if (used.contains(number)) {
            boolean happen_remove = false;

            // 정답 버튼 비우기
            for (int i = 0; i < list_cr.size(); i++) {
                if (list_cr.get(i).getItem_correct().equals(Integer.toString(number))) {
                    list_cr.get(i).setItem_correct("");
                    adapter_corrects.notifyDataSetChanged();
                    used.remove(Integer.valueOf(number));
                    unused.add(number);
                    happen_remove = true;
                    break;
                }
            }
            if (!happen_remove) {
                toast.cancel();
                toast = Toast.makeText(getApplicationContext(), "error: used > no number at corrects", Toast.LENGTH_LONG);
                toast.show();
            }



            // 사용 x
        } else if (unused.contains(number)) {
            boolean happen_fill = false;

            // 정답 버튼 빈자리 채우기
            for (int i = 0; i < list_cr.size(); i++) {
                if (list_cr.get(i).getItem_correct().equals("")) {
                    list_cr.get(i).setItem_correct(Integer.toString(number));
                    adapter_corrects.notifyDataSetChanged();

                    unused.remove(Integer.valueOf(number));
                    used.add(number);
                    happen_fill = true;
                    break;
                }
            }
            if (!happen_fill) {
                toast.cancel();
                toast = Toast.makeText(getApplicationContext(), "빈 자리가 없습니다", Toast.LENGTH_SHORT);
                toast.show();
            }



            // 어딨누
        } else {
            if (toast != null) {toast.cancel();}
            toast = Toast.makeText(getApplicationContext(), "Error: 버튼 클릭 이벤트 > used/unused", Toast.LENGTH_LONG);
            toast.show();
        }




    }



    /* corrects 버튼 클릭 이벤트 */
    public void onCorrectClickListener(int position) {

        // 값이 있다면
        if (!(list_cr.get(position).getItem_correct().equals(""))) {
            int number = Integer.parseInt(list_cr.get(position).getItem_correct());

            list_cr.get(position).setItem_correct("");
            adapter_corrects.notifyDataSetChanged();


            used.remove(Integer.valueOf(number));
            unused.add(number);
        }

    }



    /* Handler */
    @SuppressLint("HandlerLeak")
    Handler handler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            mSec = msg.arg1 % 100;
            sec = (msg.arg1 / 100) % 60;
            min = (msg.arg1 / 100) / 60;
            //1000이 1초 1000*60 은 1분 1000*60*10은 10분

            @SuppressLint("DefaultLocale") String result = String.format("%02d:%02d:%02d", min, sec, mSec);
            timeView.setText(result);
        }
    };



    /* timeThread class */
    public class timeThread implements Runnable {
        @Override
        public void run() {
            int i = 0;

            while (true) {
                while (isRunning) { //일시정지를 누르면 멈춤
                    Message msg = new Message();
                    msg.arg1 = i++;
                    handler.sendMessage(msg);

                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        runOnUiThread(new Runnable(){
                            @Override
                            public void run() {
                                timeView.setText("");
                                timeView.setText("00:00:00");
                            }
                        });
                        return; // 인터럽트 받을 경우 return
                    }
                }
            }
        }
    }



    /* 뒤로 가기 = Dialog_GameClose 띄우기 */
    @Override
    public void onBackPressed() {
        if (!R_three) {
            GameCloseDialog();
        }
    }



    /* Dialog_GameClose = 종료 dialog 설정 */
    public void GameCloseDialog() {
        // Dialog 생성
        AlertDialog.Builder Dialog_GameClose = new AlertDialog.Builder(PlayActivity.this, android.R.style.Theme_DeviceDefault_Light_Dialog);
        Dialog_GameClose.setMessage("정말 게임을 종료하시겠습니까? \n 종료하시면 되돌릴 수 없습니다")
                .setTitle("경고");

        // 버튼 설정
        // "종료" 를 눌렀을 때
        Dialog_GameClose.setPositiveButton("종료", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                toast.cancel();
                timeThread.interrupt();
                finish();
            }
            // "계속하기" 를 눌렀을 때
        }).setNeutralButton("계속하기", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
            }
        });

        // 보이기
        Dialog_GameClose.show();
    }



    /* shuffle */
    private static int[] shuffle(int[] numberList) {
        for (int i = 0; i < numberList.length; i++) {
            int a = (int) (Math.random() * numberList.length);
            int tmp = numberList[a];
            numberList[a] = numberList[i];
            numberList[i] = tmp;
        }
        return numberList;
    }


}