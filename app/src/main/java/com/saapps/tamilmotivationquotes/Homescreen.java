package com.saapps.tamilmotivationquotes;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import common.Customgridviewadapter;

public class Homescreen extends Activity {
    private ProgressBar pgsBar2;
    GridView androidGridView;
    int[] gridViewImageId = {
            R.drawable.motivation, R.drawable.inspiration, R.drawable.positive, R.drawable.life, R.drawable.attitde,
            R.drawable.business, R.drawable.shortss, R.drawable.success, R.drawable.powerful
    };
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.homescreens);
        ImageView logouts = (ImageView) findViewById(R.id.logout);

        ImageView profiles = (ImageView) findViewById(R.id.imageViewProfilePic);
        ImageView questionm = (ImageView) findViewById(R.id.questionmark);


        logouts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {







                finish();

            }


        });


        pgsBar2 = (ProgressBar) findViewById(R.id.progressBar2);

        pgsBar2.setVisibility(View.GONE);
        TextView canceled = (TextView) findViewById(R.id.cancels);
        String[] listItems = {"Motivational Quotes", "Inspirational Quotes", "Positive Quotes", "Life Quotes", "Attitude Quotes", "Business Quotes", "Short Quotes", "Success Quotes", "Powerful Quotes"};
        Customgridviewadapter adapterViewAndroid = new Customgridviewadapter(Homescreen.this, listItems, gridViewImageId);
        androidGridView = (GridView) findViewById(R.id.grid_view_image_text);
        androidGridView.setAdapter(adapterViewAndroid);
        androidGridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> parent, View view,
                                    int position, long id) {


                if (position == 0) {

                    Intent i = new Intent(Homescreen.this, Motivationstatus.class);
                    startActivity(i);
                    finish();
                }

               else if (position == 1) {

                    Intent i = new Intent(Homescreen.this, Inspirationstatus.class);
                    startActivity(i);
                    finish();
                }

                else if (position == 2) {

                    Intent i = new Intent(Homescreen.this, Positivequotes.class);
                    startActivity(i);
                    finish();
                }

                else if (position == 3) {

                    Intent i = new Intent(Homescreen.this, Lifequotes.class);
                    startActivity(i);
                    finish();
                }

                else if (position == 4) {

                    Intent i = new Intent(Homescreen.this, Attitude.class);
                    startActivity(i);
                    finish();
                }

                else if (position == 5) {

                    Intent i = new Intent(Homescreen.this, Businessquotes.class);
                    startActivity(i);
                    finish();
                }
                else if (position == 6) {

                    Intent i = new Intent(Homescreen.this, Shortquotes.class);
                    startActivity(i);
                    finish();
                }

                else if (position == 7) {

                    Intent i = new Intent(Homescreen.this, Successquotes.class);
                    startActivity(i);
                    finish();
                }

                else if (position == 8) {

                    Intent i = new Intent(Homescreen.this, PowerfulQuotes.class);
                    startActivity(i);
                    finish();
                }
            }


        });
    }

}
