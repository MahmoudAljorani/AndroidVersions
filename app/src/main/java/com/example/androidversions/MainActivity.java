package com.example.androidversions;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AndroidVersionAdapter adapter;
    private List<AndroidVersion> versionList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        // استخدام LinearLayoutManager لتنظيم العناصر عمودياً
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // تعبئة البيانات بالمعلومات المطلوبة في الجدول
        initData();

        // ربط المحول بالـ RecyclerView
        adapter = new AndroidVersionAdapter(versionList);
        recyclerView.setAdapter(adapter);
    }

    private void initData() {
        versionList = new ArrayList<>();

        // ملاحظة: تم استخدام أيقونة افتراضية مؤقتاً لتجنب الأخطاء حتى تضيف الصور الخاصة بك
        int defaultIcon = android.R.drawable.sym_def_app_icon;

        versionList.add(new AndroidVersion(defaultIcon, "Donut", "1.6"));
        versionList.add(new AndroidVersion(defaultIcon, "Éclair", "2.0-2.1"));
        versionList.add(new AndroidVersion(defaultIcon, "Froyo", "2.2-2.2.3"));
        versionList.add(new AndroidVersion(defaultIcon, "Gingerbread", "2.3-2.3.7"));
        versionList.add(new AndroidVersion(defaultIcon, "Honeycomb", "3.0-3.2.6"));
        versionList.add(new AndroidVersion(defaultIcon, "Ice Cream Sandwich", "4.0-4.0.4"));
        versionList.add(new AndroidVersion(defaultIcon, "Jelly Bean", "4.1-4.3.1"));
        versionList.add(new AndroidVersion(defaultIcon, "KitKat", "4.4-4.4.4"));
        versionList.add(new AndroidVersion(defaultIcon, "Lollipop", "5.0-5.1.1"));
        versionList.add(new AndroidVersion(defaultIcon, "Marshmallow", "6.0-6.0.1"));
        versionList.add(new AndroidVersion(defaultIcon, "Nougat", "7.0-7.1.2"));
        versionList.add(new AndroidVersion(defaultIcon, "Oreo", "8.0-8.1"));
    }
}