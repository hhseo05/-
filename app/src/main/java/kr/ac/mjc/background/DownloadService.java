package kr.ac.mjc.background;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;

import androidx.annotation.Nullable;

public class DownloadService extends Service {
    int count=0;   //0->100 까지 올라갈 변수
    Notification notification;

    final int NOTIFICATION_ID=1000;


    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId){
          //백그라운드에서 돌아갈 코드
        NotificationManager rm=getSystemService(NotificationManager.class);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.0){
            notification = new Notification.Builder(this, "download")
                    .setContentTitle("파일다운로드")
                    .setContentText("파일 다운로드중..")
                    .setOngoing(true)
                    .setProgress(100, count, false)
                    .setSmallIcon(R.mimap.ic_launcher)
                    .build()

            nm.notify(NOTIFICATION_ID,notification);

        }

        Thread t=new Thread(new Runnable() {
            @Override
            public void run() {
                for(int i=0;i<=101;i+=10){
                    count=i;
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    Log.d("DownloadService","count :"+count);
                }
            }
        });
        t.start();

        return super.onStartCommand(intent, flags, startId);
    }
}
