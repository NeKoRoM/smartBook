package com.bytedance.sdk.openadsdk.p188tN;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.C6823Sg;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.p176wN.DSW;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.google.android.gms.drive.DriveFile;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class YoT extends Dialog {
    private qsH AlY;
    private String DSW;
    private String NjR;

    /* JADX INFO: renamed from: Sg */
    private YFl f67400Sg;
    private C6826wN YFl;

    /* JADX INFO: renamed from: nc */
    private final C6945nc f67401nc;
    private String qsH;

    /* JADX INFO: renamed from: tN */
    private C6823Sg f67402tN;

    /* JADX INFO: renamed from: vc */
    private AlY f67403vc;

    /* JADX INFO: renamed from: wN */
    private qsH f67404wN;

    /* JADX INFO: loaded from: classes12.dex */
    public interface YFl {
        /* JADX INFO: renamed from: Sg */
        void mo58274Sg();

        void YFl();

        void YFl(int i3, FilterWord filterWord, String str);

        /* JADX INFO: renamed from: tN */
        void mo58275tN();
    }

    public YoT(@NonNull Context context, C6945nc c6945nc) {
        super(context, C6133qO.m57507vc(context, "tt_quick_option_dialog"));
        setCanceledOnTouchOutside(false);
        this.f67401nc = c6945nc;
    }

    private void AlY() {
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.tN.YoT.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (YoT.this.f67400Sg != null) {
                    YoT.this.f67400Sg.mo58275tN();
                }
            }
        });
    }

    private C6826wN YFl(Context context) {
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        c6826wN.setOrientation(1);
        c6826wN.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_dislike_dialog_bg"));
        DSW dsw = new DSW(context);
        dsw.setLayoutParams(new LinearLayout.LayoutParams(-1, C6957GS.m60090tN(context, 48.0f)));
        this.f67403vc = new AlY(context);
        int iM60090tN = C6957GS.m60090tN(context, 24.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM60090tN, iM60090tN);
        layoutParams.addRule(16);
        layoutParams.addRule(11);
        int iM60090tN2 = C6957GS.m60090tN(context, 10.0f);
        layoutParams.topMargin = iM60090tN2;
        layoutParams.rightMargin = iM60090tN2;
        this.f67403vc.setLayoutParams(layoutParams);
        this.f67403vc.setClickable(true);
        this.f67403vc.setFocusable(true);
        this.f67403vc.setImageDrawable(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_titlebar_close_seletor"));
        qsH qsh = new qsH(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(16);
        layoutParams2.topMargin = C6957GS.m60090tN(context, 12.0f);
        qsh.setLayoutParams(layoutParams2);
        qsh.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        qsh.setGravity(17);
        qsh.setSingleLine(true);
        qsh.setText(C6133qO.YFl(context, "tt_other_reason"));
        qsh.setTextColor(Color.parseColor("#161823"));
        qsh.setTextSize(15.0f);
        qsh.setTypeface(Typeface.defaultFromStyle(0));
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, C6957GS.m60090tN(context, 0.5f)));
        view.setBackgroundColor(Color.argb(51, 22, 24, 35));
        C6826wN c6826wN2 = new C6826wN(context);
        c6826wN2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        c6826wN2.setOrientation(1);
        C6823Sg c6823Sg = new C6823Sg(context);
        this.f67402tN = c6823Sg;
        c6823Sg.setFilters(new InputFilter[]{new InputFilter.LengthFilter(200), new InputFilter.AllCaps()});
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = C6957GS.m60090tN(context, 16.0f);
        layoutParams3.rightMargin = C6957GS.m60090tN(context, 16.0f);
        layoutParams3.topMargin = C6957GS.m60090tN(context, 11.5f);
        this.f67402tN.setLayoutParams(layoutParams3);
        this.f67402tN.setLines(4);
        this.f67402tN.setGravity(48);
        this.f67402tN.setHint(C6133qO.YFl(context, "tt_suggestion_description"));
        this.f67402tN.setTextSize(15.0f);
        this.f67402tN.setTextColor(Color.rgb(22, 24, 35));
        this.f67402tN.setHintTextColor(Color.parseColor("#57161823"));
        this.f67402tN.setBackground(null);
        this.f67402tN.setImeOptions(DriveFile.MODE_READ_ONLY);
        C6826wN c6826wN3 = new C6826wN(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        int iM60090tN3 = C6957GS.m60090tN(context, 16.0f);
        int iM60090tN4 = C6957GS.m60090tN(context, 17.0f);
        c6826wN3.setPadding(iM60090tN3, iM60090tN4, iM60090tN3, iM60090tN4);
        c6826wN3.setLayoutParams(layoutParams4);
        c6826wN3.setOrientation(0);
        this.AlY = new qsH(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2);
        layoutParams5.weight = 1.0f;
        layoutParams5.gravity = 8388611;
        this.AlY.setLayoutParams(layoutParams5);
        this.AlY.setText(String.format("0%s", "/200"));
        this.AlY.setGravity(8388611);
        this.AlY.setTextColor(Color.parseColor("#57161823"));
        this.AlY.setTextSize(15.0f);
        this.f67404wN = new qsH(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 8388613;
        this.f67404wN.setLayoutParams(layoutParams6);
        this.f67404wN.setTextSize(14.0f);
        this.f67404wN.setTextColor(-1);
        this.f67404wN.setVisibility(0);
        this.f67404wN.setSingleLine(true);
        int iM60090tN5 = C6957GS.m60090tN(context, 27.0f);
        int iM60090tN6 = C6957GS.m60090tN(context, 5.0f);
        this.f67404wN.setPadding(iM60090tN5, iM60090tN6, iM60090tN5, iM60090tN6);
        int iM60090tN7 = C6957GS.m60090tN(context, 6.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float f3 = iM60090tN7;
        gradientDrawable.setCornerRadius(f3);
        int iRgb = Color.rgb(254, 44, 85);
        gradientDrawable.setColor(iRgb);
        gradientDrawable.setAlpha(102);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(f3);
        gradientDrawable2.setColor(iRgb);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_enabled}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        this.f67404wN.setBackground(stateListDrawable);
        this.f67404wN.setText(C6133qO.YFl(context, "tt_done"));
        this.f67404wN.setEnabled(false);
        c6826wN.addView(dsw);
        c6826wN.addView(view);
        c6826wN.addView(c6826wN2);
        dsw.addView(this.f67403vc);
        dsw.addView(qsh);
        c6826wN2.addView(this.f67402tN);
        c6826wN2.addView(c6826wN3);
        c6826wN3.addView(this.AlY);
        c6826wN3.addView(this.f67404wN);
        return c6826wN;
    }

    private void YFl(View view) {
        YFl((EditText) this.f67402tN);
        C6945nc c6945nc = this.f67401nc;
        if (c6945nc != null) {
            String strDSW = c6945nc.DSW();
            if (!TextUtils.isEmpty(strDSW)) {
                this.f67402tN.setText(strDSW);
                this.AlY.setText(String.format(Locale.getDefault(), "%d%s", Integer.valueOf(strDSW.length()), "/200"));
            }
            this.f67404wN.setEnabled(true ^ TextUtils.isEmpty(strDSW));
        }
        this.f67404wN.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.tN.YoT.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String string = YoT.this.f67402tN.getText().toString();
                if (YoT.this.f67400Sg != null) {
                    YoT.this.f67400Sg.YFl(4, C6945nc.YFl, string);
                }
                YoT.this.dismiss();
            }
        });
        this.f67403vc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.tN.YoT.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (YoT.this.f67400Sg != null) {
                    YoT.this.f67400Sg.mo58274Sg();
                }
                YoT.this.dismiss();
            }
        });
        this.f67402tN.addTextChangedListener(new TextWatcher() { // from class: com.bytedance.sdk.openadsdk.tN.YoT.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                qsH qsh;
                int iRound = Math.round(charSequence.length());
                YoT.this.AlY.setText(iRound + "/200");
                boolean z2 = true;
                if (iRound <= 0) {
                    qsh = YoT.this.f67404wN;
                    if (YoT.this.f67401nc == null || TextUtils.isEmpty(YoT.this.f67401nc.DSW())) {
                        z2 = false;
                    }
                } else if (YoT.this.f67404wN.isEnabled()) {
                    return;
                } else {
                    qsh = YoT.this.f67404wN;
                }
                qsh.setEnabled(z2);
            }
        });
    }

    public static void YFl(EditText editText) {
        editText.setFilters(new InputFilter[]{new InputFilter() { // from class: com.bytedance.sdk.openadsdk.tN.YoT.4
            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i3, int i4, Spanned spanned, int i5, int i6) {
                while (i3 < i4) {
                    int type = Character.getType(charSequence.charAt(i3));
                    if (type == 19 || type == 28) {
                        return "";
                    }
                    i3++;
                }
                return null;
            }
        }, new InputFilter.LengthFilter(200)});
    }

    /* JADX INFO: renamed from: tN */
    private void m60025tN() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        Window window = getWindow();
        if (window != null) {
            if (window.getDecorView() != null) {
                window.getDecorView().setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m60027Sg() {
        InputMethodManager inputMethodManager;
        C6823Sg c6823Sg = this.f67402tN;
        if (c6823Sg == null || (inputMethodManager = (InputMethodManager) c6823Sg.getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.YFl.getWindowToken(), 0);
    }

    public void YFl() {
        C6823Sg c6823Sg = this.f67402tN;
        if (c6823Sg == null) {
            return;
        }
        c6823Sg.requestFocus();
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(5);
        }
    }

    public void YFl(YFl yFl) {
        this.f67400Sg = yFl;
    }

    public void YFl(String str) {
        this.NjR = str;
    }

    public void YFl(String str, String str2) {
        this.DSW = str;
        this.qsH = str2;
        C6945nc c6945nc = this.f67401nc;
        if (c6945nc != null) {
            c6945nc.AlY(str2);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        m60027Sg();
        super.dismiss();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C6826wN c6826wNYFl = YFl(C6707lG.YFl());
        this.YFl = c6826wNYFl;
        setContentView(c6826wNYFl);
        YFl(this.YFl);
        m60025tN();
        YFl();
        AlY();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        YFl yFl = this.f67400Sg;
        if (yFl != null) {
            yFl.YFl();
        }
    }
}
