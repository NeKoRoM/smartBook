package com.p346my.target;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.my.target.v */
/* JADX INFO: loaded from: classes.dex */
public class C18067v extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public final TextView f129298a;

    /* JADX INFO: renamed from: b */
    public final View f129299b;

    /* JADX INFO: renamed from: c */
    public String f129300c;

    /* JADX INFO: renamed from: d */
    public a f129301d;

    /* JADX INFO: renamed from: com.my.target.v$a */
    /* JADX INFO: loaded from: classes14.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo117185a();
    }

    public C18067v(Context context) {
        super(context);
        TextView textView = new TextView(context);
        this.f129298a = textView;
        textView.setTextColor(-1);
        textView.setTypeface(null, 1);
        textView.setTextSize(2, 20.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) TypedValue.applyDimension(1, 8.0f, getContext().getResources().getDisplayMetrics());
        layoutParams.addRule(15);
        layoutParams.addRule(1, 256);
        addView(textView, layoutParams);
        setBackgroundColor(-7829368);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, (int) (C17881ka.m117153a() + 0.5f));
        layoutParams2.addRule(12);
        View view = new View(context);
        this.f129299b = view;
        view.setBackgroundColor(-10066330);
        addView(view, layoutParams2);
        C17907m2 c17907m2 = new C17907m2(context);
        c17907m2.m117307a(AbstractC17694a0.m116395a(), false);
        c17907m2.setId(256);
        c17907m2.setOnClickListener(new View.OnClickListener() { // from class: com.my.target.ue
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f129297b.m118048a(view2);
            }
        });
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = (int) TypedValue.applyDimension(1, 5.0f, getContext().getResources().getDisplayMetrics());
        layoutParams3.addRule(15);
        layoutParams3.addRule(9);
        c17907m2.setLayoutParams(layoutParams3);
        addView(c17907m2);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m118048a(View view) {
        a aVar = this.f129301d;
        if (aVar != null) {
            aVar.mo117185a();
        }
    }

    @Nullable
    public String getTitle() {
        return this.f129300c;
    }

    public void setMainColor(int i3) {
        setBackgroundColor(i3);
    }

    public void setOnCloseClickListener(@Nullable a aVar) {
        this.f129301d = aVar;
    }

    public void setStripeColor(int i3) {
        this.f129299b.setBackgroundColor(i3);
    }

    public void setTitle(@Nullable String str) {
        this.f129300c = str;
        this.f129298a.setText(str);
    }

    public void setTitleColor(int i3) {
        this.f129298a.setTextColor(i3);
    }
}
