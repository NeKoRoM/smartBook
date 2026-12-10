package com.mbridge.msdk.mbsignalcommon.commonwebview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16494ak;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ToolBar extends LinearLayout {
    public static final String BACKWARD = "backward";
    public static final String EXITS = "exits";
    public static final String FORWARD = "forward";
    public static final String OPEN_BY_BROWSER = "open_by_browser";
    public static final String REFRESH = "refresh";
    public String title;
    public TextView titleView;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static class C16611a {

        /* JADX INFO: renamed from: b */
        public static int f124088b = 40;

        /* JADX INFO: renamed from: c */
        public static int f124089c = 10;

        /* JADX INFO: renamed from: a */
        public int f124090a;
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static class C16612b {

        /* JADX INFO: renamed from: a */
        public String f124091a;

        /* JADX INFO: renamed from: b */
        public String f124092b;

        /* JADX INFO: renamed from: c */
        public boolean f124093c = true;

        /* JADX INFO: renamed from: d */
        public View.OnClickListener f124094d;

        public C16612b(String str) {
            this.f124091a = str;
        }
    }

    public ToolBar(Context context) {
        super(context);
        m113498a();
    }

    public ToolBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m113498a();
    }

    public ToolBar(Context context, AttributeSet attributeSet, C16611a c16611a, List<C16612b> list) {
        super(context, attributeSet);
        m113499a(c16611a, list);
    }

    public ToolBar(Context context, AttributeSet attributeSet, List<C16612b> list) {
        super(context, attributeSet);
        m113500a(list);
    }

    public ToolBar(Context context, C16611a c16611a, List<C16612b> list) {
        super(context);
        m113499a(c16611a, list);
    }

    public ToolBar(Context context, List<C16612b> list) {
        super(context);
        m113500a(list);
    }

    /* JADX INFO: renamed from: a */
    private void m113498a() {
        setOrientation(0);
        try {
            int iM113019a = C16494ak.m113019a(getContext(), 10.0f);
            setPadding(0, iM113019a, 0, iM113019a);
        } catch (Exception unused) {
        }
        try {
            ImageView imageView = (ImageView) m113501b();
            imageView.setTag(BACKWARD);
            imageView.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_cm_backward", "drawable", C16315c.m112030m().m111993g())));
            addView(imageView);
        } catch (Exception unused2) {
        }
        try {
            ImageView imageView2 = (ImageView) m113501b();
            imageView2.setTag(FORWARD);
            imageView2.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_cm_forward", "drawable", C16315c.m112030m().m111993g())));
            addView(imageView2);
        } catch (Exception unused3) {
        }
        try {
            ImageView imageView3 = (ImageView) m113501b();
            imageView3.setTag(REFRESH);
            imageView3.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_cm_refresh", "drawable", C16315c.m112030m().m111993g())));
            addView(imageView3);
        } catch (Exception unused4) {
        }
        try {
            ImageView imageView4 = (ImageView) m113501b();
            imageView4.setTag(OPEN_BY_BROWSER);
            imageView4.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_cm_browser", "drawable", C16315c.m112030m().m111993g())));
            addView(imageView4);
        } catch (Exception unused5) {
        }
        try {
            ImageView imageView5 = (ImageView) m113501b();
            imageView5.setTag(EXITS);
            imageView5.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_cm_exits", "drawable", C16315c.m112030m().m111993g())));
            addView(imageView5);
        } catch (Exception unused6) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m113499a(C16611a c16611a, List<C16612b> list) {
        setOrientation(0);
        try {
            int iM113019a = C16494ak.m113019a(getContext(), 10.0f);
            setPadding(0, iM113019a, C16494ak.m113019a(getContext(), 20.0f), iM113019a);
        } catch (Exception unused) {
        }
        try {
            for (C16612b c16612b : list) {
                ImageView imageView = (ImageView) m113501b();
                imageView.setTag(c16612b.f124091a);
                imageView.setImageDrawable(getResources().getDrawable(getResources().getIdentifier(c16612b.f124092b, "drawable", C16315c.m112030m().m111993g())));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C16611a.f124088b, -1);
                layoutParams.setMargins(32, 0, 32, 0);
                imageView.setLayoutParams(layoutParams);
                imageView.setOnClickListener(c16612b.f124094d);
                if (!c16612b.f124093c) {
                    imageView.setVisibility(8);
                }
                addView(imageView);
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m113500a(List<C16612b> list) {
        setOrientation(0);
        try {
            int iM113019a = C16494ak.m113019a(getContext(), 10.0f);
            setPadding(0, iM113019a, 0, iM113019a);
        } catch (Exception unused) {
        }
        try {
            for (C16612b c16612b : list) {
                ImageView imageView = (ImageView) m113501b();
                imageView.setTag(c16612b.f124091a);
                imageView.setImageDrawable(getResources().getDrawable(getResources().getIdentifier(c16612b.f124092b, "drawable", C16315c.m112030m().m111993g())));
                imageView.setOnClickListener(c16612b.f124094d);
                if (!c16612b.f124093c) {
                    imageView.setVisibility(8);
                }
                addView(imageView);
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: b */
    private View m113501b() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        imageView.setLayoutParams(layoutParams);
        imageView.setClickable(true);
        return imageView;
    }

    public View getItem(String str) {
        return findViewWithTag(str);
    }

    public void hideTitle() {
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setText("");
        }
    }

    public void setButtonIcon(String str, String str2) {
        ((ImageView) findViewWithTag(str)).setImageDrawable(getResources().getDrawable(getResources().getIdentifier(str2, "drawable", C16315c.m112030m().m111993g())));
    }

    public void setOnItemClickListener(View.OnClickListener onClickListener) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).setOnClickListener(onClickListener);
        }
    }

    public void setTitle(String str) {
        setTitle(str, -16777216);
    }

    public void setTitle(String str, int i3) {
        this.title = str;
        if (this.titleView == null) {
            TextView textView = new TextView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.weight = 1.0f;
            textView.setLayoutParams(layoutParams);
            textView.setClickable(true);
            this.titleView = textView;
            textView.setPadding(64, 0, 10, 0);
            this.titleView.setTextColor(i3);
            addView(this.titleView, 0);
        }
        this.titleView.setText(str);
    }

    public void showTitle() {
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setText(this.title);
        }
    }
}
