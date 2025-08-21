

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

public class Inspirationstatus extends Activity implements View.OnClickListener {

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




                Intent intent = new Intent(Inspirationstatus.this, Homescreen.class);


                startActivity(intent);



            }


        });

        menub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {




                Intent intent = new Intent(Inspirationstatus.this, Homescreen.class);


                startActivity(intent);



            }


        });

        cancelb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {




                Intent intent = new Intent(Inspirationstatus.this, Homescreen.class);


                startActivity(intent);



            }


        });


        Context context;
        Resources resources;
        context = LocaleHelper.setLocale(Inspirationstatus.this, "ta");
        resources = context.getResources();
        String tamilmotiv = resources.getString(R.string.inspirat1);
        String tamilmotiv2 = resources.getString(R.string.iinspirat2);
        String tamilmotiv3 = resources.getString(R.string.inspirat3);

        String tamilmotiv4 = resources.getString(R.string.inspirat4);
        String tamilmotiv5 = resources.getString(R.string.inspirat5);
        String tamilmotiv6 = resources.getString(R.string.inspirat6);
        String tamilmotiv7 = resources.getString(R.string.inspirat7);
        String tamilmotiv8 = resources.getString(R.string.inspirat8);
        String tamilmotiv9 = resources.getString(R.string.inspirat9);
        String tamilmotiv10 = resources.getString(R.string.inspirat10);
        String tamilmotiv11 = resources.getString(R.string.inspirat11);
        String tamilmotiv12 = resources.getString(R.string.inspirat12);
        String tamilmotiv13 = resources.getString(R.string.inspirat13);
        String tamilmotiv14 = resources.getString(R.string.inspirat14);
        String tamilmotiv15 = resources.getString(R.string.inspirat15);
        String tamilmotiv16 = resources.getString(R.string.inspirat16);
        String tamilmotiv17 = resources.getString(R.string.inspirat17);
        String tamilmotiv18 = resources.getString(R.string.inspirat18);
        String tamilmotiv19 = resources.getString(R.string.inspirat19);
        String tamilmotiv20 = resources.getString(R.string.inspirat20);
        String tamilmotiv21 = resources.getString(R.string.inspirat21);
        String tamilmotiv22 = resources.getString(R.string.inspirat22);
        String tamilmotiv23 = resources.getString(R.string.inspirat23);
        String tamilmotiv24 = resources.getString(R.string.inspirat24);
        String tamilmotiv25 = resources.getString(R.string.inspirat25);
        String tamilmotiv26 = resources.getString(R.string.inspirat26);
        String tamilmotiv27 = resources.getString(R.string.inspirat27);
        String tamilmotiv28 = resources.getString(R.string.inspirat28);
        String tamilmotiv29 = resources.getString(R.string.inspirat29);
        String tamilmotiv30 = resources.getString(R.string.inspirat30);
        String tamilmotiv31 = resources.getString(R.string.inspirat31);
        String tamilmotiv32 = resources.getString(R.string.inspirat32);
        String tamilmotiv33 = resources.getString(R.string.inspirat33);
        String tamilmotiv34 = resources.getString(R.string.inspirat34);
        String tamilmotiv35 = resources.getString(R.string.inspirat35);
        String tamilmotiv36 = resources.getString(R.string.inspirat36);
        String tamilmotiv37 = resources.getString(R.string.inspirat37);
        String tamilmotiv38 = resources.getString(R.string.inspirat38);
        String tamilmotiv39 = resources.getString(R.string.inspirat39);
        String tamilmotiv40 = resources.getString(R.string.inspirat40);
        String tamilmotiv41 = resources.getString(R.string.inspirat41);
        String tamilmotiv42 = resources.getString(R.string.inspirat42);
        String tamilmotiv43 = resources.getString(R.string.inspirat43);
        String tamilmotiv44 = resources.getString(R.string.inspirat44);
        String tamilmotiv45 = resources.getString(R.string.inspirat45);
        String tamilmotiv46 = resources.getString(R.string.inspirat46);
        String tamilmotiv47 = resources.getString(R.string.inspirat47);
        String tamilmotiv48 = resources.getString(R.string.inspirat48);
        String tamilmotiv49 = resources.getString(R.string.inspirat49);
        String tamilmotiv50 = resources.getString(R.string.inspirat50);


        String[] images = {tamilmotiv, tamilmotiv2,
                tamilmotiv3, tamilmotiv4, tamilmotiv5, tamilmotiv6, tamilmotiv7, tamilmotiv8, tamilmotiv9, tamilmotiv10,
                tamilmotiv11, tamilmotiv12, tamilmotiv13, tamilmotiv14, tamilmotiv15, tamilmotiv16, tamilmotiv17, tamilmotiv18, tamilmotiv19, tamilmotiv20,
                tamilmotiv21, tamilmotiv22, tamilmotiv23, tamilmotiv24, tamilmotiv25, tamilmotiv26, tamilmotiv27, tamilmotiv28, tamilmotiv29, tamilmotiv30,
                tamilmotiv31, tamilmotiv32, tamilmotiv33, tamilmotiv34, tamilmotiv35, tamilmotiv36, tamilmotiv37, tamilmotiv38, tamilmotiv39, tamilmotiv40,
                tamilmotiv41, tamilmotiv42, tamilmotiv43, tamilmotiv44, tamilmotiv45, tamilmotiv46, tamilmotiv47, tamilmotiv48, tamilmotiv49, tamilmotiv50
        };

        mViewPagerAdapter = new ViewPagerAdapter(Inspirationstatus.this, images);

        //Adding the Adapter to the ViewPager
        mViewPager.setAdapter(mViewPagerAdapter);





    }

    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleHelper.onAttach(base));
    }


    public boolean onKeyDown(int keyCode, KeyEvent event) {

        if (keyCode == KeyEvent.KEYCODE_BACK) {


            Intent intent = new Intent(Inspirationstatus.this, Homescreen.class);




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