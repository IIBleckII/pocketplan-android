package com.example.pocketplan;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pocketplan.domain.AllocationType;
import com.example.pocketplan.domain.BudgetCategory;
import com.example.pocketplan.domain.MaximumLimitBehavior;
import com.example.pocketplan.domain.MaximumLimitType;
import com.example.pocketplan.domain.MoneyUtils;

import java.math.BigDecimal;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        BudgetCategory a = new BudgetCategory(0, " a", false, AllocationType.PERCENTAGE, 10, true, false, 0, null, null, null, null, null, "a", null, false, false);
        System.out.println(a.getMaximumLimit());
        a.setAccumulative(false);
        System.out.println(a.getMaximumLimit());
        System.out.println(MoneyUtils.format(1));
        System.out.println(MoneyUtils.format(MoneyUtils.toCents(new BigDecimal("10000"))));
    }
}