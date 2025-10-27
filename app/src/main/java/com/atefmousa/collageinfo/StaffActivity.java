package com.atefmousa.collageinfo;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class StaffActivity extends AppCompatActivity {
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalied);

        StaffInfo[] staff_info = {new StaffInfo("Rouaia", "rouaia@mail.com", "0612345678"),
                                  new StaffInfo("Rana", "rana@mail.com", "0623456789"),
                                  new StaffInfo("Ansam", "ansam@mail.com", "0634567890"),
                                  new StaffInfo("M7md", "m7md@mail.com", "0645678901")};

        ArrayAdapter<StaffInfo> adapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1, staff_info);
        ListView listView = findViewById(R.id.listView);
        listView.setAdapter(adapter);
    }
}
