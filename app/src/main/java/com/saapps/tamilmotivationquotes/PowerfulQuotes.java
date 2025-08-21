/*package com.saapps.tamilmotivationquotes;

public class Positivequotes {
}*/


package com.saapps.tamilmotivationquotes;


import androidx.viewpager.widget.ViewPager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;


import common.LocaleHelper;

public class PowerfulQuotes extends Activity implements View.OnClickListener {

    //creating object of ViewPager
    ViewPager mViewPager;
    private ImageView cancelb,Logout;




    //Creating Object of ViewPagerAdapter
    ViewPagerAdapter mViewPagerAdapter;


    @SuppressLint("NewApi")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.quotesmainv);
        mViewPager = (ViewPager)findViewById(R.id.viewPagerMain);

        cancelb   = (ImageView) findViewById(R.id.cancel);

        TextView menub = (TextView) findViewById(R.id.menupage);
        Logout   = (ImageView) findViewById(R.id.logout);

        // TextView share = (TextView) findViewById(R.id.share);
        cancelb.setOnClickListener(this);

        Logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {




                Intent intent = new Intent(PowerfulQuotes.this, Homescreen.class);


                startActivity(intent);



            }


        });

        menub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {




                Intent intent = new Intent(PowerfulQuotes.this, Homescreen.class);


                startActivity(intent);



            }


        });

        cancelb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {




                Intent intent = new Intent(PowerfulQuotes.this, Homescreen.class);


                startActivity(intent);



            }


        });


        Context context;
        Resources resources;
        context = LocaleHelper.setLocale(PowerfulQuotes.this, "ta");
        resources = context.getResources();
        String tamilmotiv = resources.getString(R.string.p1);
        String tamilmotiv2 = resources.getString(R.string.p2);
        String tamilmotiv3 = resources.getString(R.string.p3);

        String tamilmotiv4 = resources.getString(R.string.p4);
        String tamilmotiv5 = resources.getString(R.string.p5);
        String tamilmotiv6 = resources.getString(R.string.p6);
        String tamilmotiv7 = resources.getString(R.string.p7);
        String tamilmotiv8 = resources.getString(R.string.p8);
        String tamilmotiv9 = resources.getString(R.string.p9);
        String tamilmotiv10 = resources.getString(R.string.p10);
        String tamilmotiv11 = resources.getString(R.string.p11);
        String tamilmotiv12 = resources.getString(R.string.p12);
        String tamilmotiv13 = resources.getString(R.string.p13);
        String tamilmotiv14 = resources.getString(R.string.p14);
        String tamilmotiv15 = resources.getString(R.string.p15);
        String tamilmotiv16 = resources.getString(R.string.p16);
        String tamilmotiv17 = resources.getString(R.string.p17);
        String tamilmotiv18 = resources.getString(R.string.p18);
        String tamilmotiv19 = resources.getString(R.string.p19);
        String tamilmotiv20 = resources.getString(R.string.p20);
        String tamilmotiv21 = resources.getString(R.string.p21);
        String tamilmotiv22 = resources.getString(R.string.p22);
        String tamilmotiv23 = resources.getString(R.string.p23);
        String tamilmotiv24 = resources.getString(R.string.p24);
        String tamilmotiv25 = resources.getString(R.string.p25);
        String tamilmotiv26 = resources.getString(R.string.p26);
        String tamilmotiv27 = resources.getString(R.string.p27);
        String tamilmotiv28 = resources.getString(R.string.p28);
        String tamilmotiv29 = resources.getString(R.string.p29);
        String tamilmotiv30 = resources.getString(R.string.p30);
        String tamilmotiv31 = resources.getString(R.string.p31);
        String tamilmotiv32 = resources.getString(R.string.p32);
        String tamilmotiv33 = resources.getString(R.string.p33);
        String tamilmotiv34 = resources.getString(R.string.p34);
        String tamilmotiv35 = resources.getString(R.string.p35);
        String tamilmotiv36 = resources.getString(R.string.p36);
        String tamilmotiv37 = resources.getString(R.string.p37);
        String tamilmotiv38 = resources.getString(R.string.p38);
        String tamilmotiv39 = resources.getString(R.string.p39);
        String tamilmotiv40 = resources.getString(R.string.p40);
        String tamilmotiv41 = resources.getString(R.string.p41);
        String tamilmotiv42 = resources.getString(R.string.p42);
        String tamilmotiv43 = resources.getString(R.string.p43);
        String tamilmotiv44 = resources.getString(R.string.p44);
        String tamilmotiv45 = resources.getString(R.string.p45);
        String tamilmotiv46 = resources.getString(R.string.p46);
        String tamilmotiv47 = resources.getString(R.string.p47);
        String tamilmotiv48 = resources.getString(R.string.p48);
        String tamilmotiv49 = resources.getString(R.string.p49);
        String tamilmotiv50 = resources.getString(R.string.p50);


        String[] images = {tamilmotiv, tamilmotiv2,
                tamilmotiv3, tamilmotiv4, tamilmotiv5, tamilmotiv6, tamilmotiv7, tamilmotiv8, tamilmotiv9, tamilmotiv10,
                tamilmotiv11, tamilmotiv12, tamilmotiv13, tamilmotiv14, tamilmotiv15, tamilmotiv16, tamilmotiv17, tamilmotiv18, tamilmotiv19, tamilmotiv20,
                tamilmotiv21, tamilmotiv22, tamilmotiv23, tamilmotiv24, tamilmotiv25, tamilmotiv26, tamilmotiv27, tamilmotiv28, tamilmotiv29, tamilmotiv30,
                tamilmotiv31, tamilmotiv32, tamilmotiv33, tamilmotiv34, tamilmotiv35, tamilmotiv36, tamilmotiv37, tamilmotiv38, tamilmotiv39, tamilmotiv40,
                tamilmotiv41, tamilmotiv42, tamilmotiv43, tamilmotiv44, tamilmotiv45, tamilmotiv46, tamilmotiv47, tamilmotiv48, tamilmotiv49, tamilmotiv50
        };

        mViewPagerAdapter = new ViewPagerAdapter(PowerfulQuotes.this, images);

        //Adding the Adapter to the ViewPager
        mViewPager.setAdapter(mViewPagerAdapter);





    }

    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleHelper.onAttach(base));
    }


    public boolean onKeyDown(int keyCode, KeyEvent event) {

        if (keyCode == KeyEvent.KEYCODE_BACK) {


            Intent intent = new Intent(PowerfulQuotes.this, Homescreen.class);




            startActivity(intent);
            finish();
            return true;
        }
        return super.onKeyDown(keyCode, event);

    }

    @Override
    public void onClick(View view) {

    }
}