package com.jc.espff;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(7, 13, 24);
    private final int panel = Color.rgb(15, 26, 44);
    private final int blue = Color.rgb(32, 184, 255);
    private LinearLayout root;
    private TextView demoStatus;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(24));
        root.setBackgroundColor(bg);
        scroll.addView(root);
        setContentView(scroll);

        TextView brand = text("JC ESP FF", 29, Color.WHITE, true);
        root.addView(brand);
        TextView sub = text("PAINEL DE DEMONSTRAÇÃO  •  ANDROID", 11, blue, true);
        LinearLayout.LayoutParams sp = params(-2, -2); sp.topMargin = dp(5); root.addView(sub, sp);
        TextView note = text("Modo visual: os indicadores abaixo são fictícios e servem apenas para testar o painel. O app não lê nem altera o Free Fire.", 13, Color.LTGRAY, false);
        LinearLayout.LayoutParams np = params(-1, -2); np.topMargin = dp(18); np.bottomMargin = dp(18); root.addView(note, np);

        section("CONTROLES ESP");
        addToggle("ESP BOX", "Exibe caixas de exemplo na prévia.", true);
        addToggle("ESP LINHA", "Exibe linhas ilustrativas na prévia.", true);
        addToggle("ESP NOME", "Exibe nomes fictícios na prévia.", true);
        addToggle("ESP DISTÂNCIA", "Exibe distâncias simuladas.", true);
        addToggle("MENU FLUTUANTE", "Alterna o botão demonstrativo dentro deste app.", false);

        section("PRÉVIA DE INDICADORES");
        demoStatus = text("DEMONSTRAÇÃO ATIVA", 12, blue, true);
        root.addView(demoStatus);
        addPreview("JOGADOR EXEMPLO 01", "24 m", "BOX  •  LINHA  •  NOME  •  DISTÂNCIA");
        addPreview("JOGADOR EXEMPLO 02", "51 m", "BOX  •  LINHA  •  NOME  •  DISTÂNCIA");

        TextView footer = text("JC ESP FF  |  VERSÃO 1.0", 10, Color.GRAY, true);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams fp = params(-1, -2); fp.topMargin = dp(28); root.addView(footer, fp);
    }

    private void section(String label) {
        TextView t = text(label, 12, blue, true);
        LinearLayout.LayoutParams p = params(-1, -2); p.topMargin = dp(20); p.bottomMargin = dp(10); root.addView(t, p);
    }

    private void addToggle(String title, String desc, boolean checked) {
        LinearLayout card = new LinearLayout(this);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(dp(14), dp(12), dp(12), dp(12));
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setBackground(round(panel, 14));
        LinearLayout left = new LinearLayout(this); left.setOrientation(LinearLayout.VERTICAL);
        TextView name = text(title, 14, Color.WHITE, true);
        TextView detail = text(desc, 11, Color.LTGRAY, false);
        left.addView(name); LinearLayout.LayoutParams d = params(-1, -2); d.topMargin = dp(4); left.addView(detail, d);
        card.addView(left, new LinearLayout.LayoutParams(0, -2, 1));
        Switch sw = new Switch(this); sw.setButtonTintList(null); sw.setChecked(checked);
        sw.setOnCheckedChangeListener((button, value) -> {
            if (title.equals("MENU FLUTUANTE")) Toast.makeText(this, value ? "Botão demonstrativo ativado" : "Botão demonstrativo desativado", Toast.LENGTH_SHORT).show();
            refreshPreview();
        });
        card.addView(sw);
        LinearLayout.LayoutParams cp = params(-1, -2); cp.bottomMargin = dp(9); root.addView(card, cp);
    }

    private void addPreview(String name, String distance, String tags) {
        LinearLayout card = new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL); card.setPadding(dp(14), dp(13), dp(14), dp(13)); card.setBackground(round(Color.rgb(10, 35, 54), 12));
        TextView n = text(name, 14, Color.WHITE, true); card.addView(n);
        TextView d = text("DISTÂNCIA SIMULADA: " + distance, 12, blue, true); LinearLayout.LayoutParams dp = params(-2, -2); dp.topMargin = dp(5); card.addView(d, dp);
        TextView t = text(tags, 10, Color.LTGRAY, false); LinearLayout.LayoutParams tp = params(-2, -2); tp.topMargin = dp(5); card.addView(t, tp);
        LinearLayout.LayoutParams cp = params(-1, -2); cp.bottomMargin = dp(9); root.addView(card, cp);
    }

    private void refreshPreview() {
        if (demoStatus != null) demoStatus.setText("DEMONSTRAÇÃO ATIVA  •  CONTROLES LOCAIS");
    }
    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    private GradientDrawable round(int color, int radius) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius)); d.setStroke(dp(1), Color.rgb(25, 68, 98)); return d;
    }
    private LinearLayout.LayoutParams params(int w, int h) { return new LinearLayout.LayoutParams(w, h); }
    private int dp(int v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
}
