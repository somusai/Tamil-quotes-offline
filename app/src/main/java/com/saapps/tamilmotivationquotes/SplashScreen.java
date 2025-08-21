package com.saapps.tamilmotivationquotes;


import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.KeyEvent;
 import android.widget.ProgressBar;


public class SplashScreen extends Activity {
    //private InAppUpdate inAppUpdate;


    //  private AppUpdateManager appUpdateManager;
    // private ActivityResultLauncher<IntentSenderRequest> activityResultLauncher;
    private ProgressBar spinner;
    @SuppressLint({"UnsafeOptInUsageError", "NewApi"})
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.splashs);
        spinner = (ProgressBar) findViewById(R.id.idPBLoading);

        /*inAppUpdate = new InAppUpdate(SplashScreen.this);
        inAppUpdate.checkForAppUpdate();*/
        new Handler().postDelayed(new Runnable() {


            @Override
            public void run() {
                // This method will be executed once the timer is over
                Intent i = new Intent(SplashScreen.this, Homescreen.class);
                startActivity(i);
                finish();

            }
        }, 200);
    }








    @Override
    protected void onResume() {
        super.onResume();
     }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        //  inAppUpdate.onDestroy();
    }
    public boolean onKeyDown(int keyCode, KeyEvent event) {

        if (keyCode == KeyEvent.KEYCODE_BACK) {

            Intent i = new Intent(SplashScreen.this,SplashScreen.class);
            startActivity(i);

            return true;
        }
        return super.onKeyDown(keyCode, event);

    }


}

