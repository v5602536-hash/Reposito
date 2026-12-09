package com.astra.proai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    private TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.CENTER); if (bold) t.setTypeface(null, Typeface.BOLD); t.setPadding(dp(10), dp(10), dp(10), dp(10)); return t;
    }
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL); root.setPadding(dp(18), dp(28), dp(18), dp(18));
        root.setBackgroundColor(Color.rgb(12, 17, 28));
        TextView title = text("ASTRA PRO AI", 27, Color.WHITE, true); root.addView(title);
        TextView sub = text("مساعد تحليل الإشارات", 17, Color.rgb(70, 220, 150), true); root.addView(sub);
        TextView market = text("السوق: Bitcoin OTC     |     الفريم: 5 دقائق", 16, Color.WHITE, true);
        market.setBackgroundColor(Color.rgb(27, 38, 55)); market.setPadding(dp(8), dp(18), dp(8), dp(18));
        LinearLayout.LayoutParams mp = new LinearLayout.LayoutParams(-1, -2); mp.topMargin = dp(24); root.addView(market, mp);
        TextView balance = text("وضع الحساب: تجريبي فقط\nلا يوجد اتصال مباشر بمنصة Olymptrade", 16, Color.LTGRAY, false);
        balance.setBackgroundColor(Color.rgb(27, 38, 55)); LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, -2); bp.topMargin = dp(12); root.addView(balance, bp);
        TextView signal = text("بانتظار بيانات السوق\nلا توجد إشارة مؤكدة حالياً", 20, Color.rgb(255, 210, 90), true);
        signal.setBackgroundColor(Color.rgb(39, 43, 50)); LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, dp(145)); sp.topMargin = dp(26); root.addView(signal, sp);
        TextView indicators = text("المؤشرات المخطط لها: RSI  •  EMA  •  MACD\nقوة الإشارة وسجل النتائج ستُفعّل بعد ربط مصدر بيانات موثوق.", 14, Color.WHITE, false);
        LinearLayout.LayoutParams ip = new LinearLayout.LayoutParams(-1, -2); ip.topMargin = dp(18); root.addView(indicators, ip);
        TextView warning = text("تنبيه: هذه نسخة واجهة أولية وليست نظام تداول أو توصية مالية. لا تنفذ صفقات ولا تتصل بحسابك.", 13, Color.rgb(255, 150, 150), false);
        LinearLayout.LayoutParams wp = new LinearLayout.LayoutParams(-1, -2); wp.topMargin = dp(18); root.addView(warning, wp);
        setContentView(root);
    }
}
