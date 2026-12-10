package com.applovin.impl;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: renamed from: com.applovin.impl.bc */
/* JADX INFO: loaded from: classes11.dex */
public class C4209bc {

    /* JADX INFO: renamed from: a */
    public TextView f53328a;

    /* JADX INFO: renamed from: b */
    public TextView f53329b;

    /* JADX INFO: renamed from: c */
    public ImageView f53330c;

    /* JADX INFO: renamed from: d */
    public ImageView f53331d;

    /* JADX INFO: renamed from: e */
    private C4245cc f53332e;

    /* JADX INFO: renamed from: f */
    private int f53333f;

    /* JADX INFO: renamed from: a */
    public int m46533a() {
        return this.f53333f;
    }

    /* JADX INFO: renamed from: a */
    public void m46534a(int i3) {
        this.f53333f = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m46535a(C4245cc c4245cc) {
        this.f53332e = c4245cc;
        this.f53328a.setText(c4245cc.mo46822k());
        this.f53328a.setTextColor(c4245cc.m46823l());
        if (this.f53329b != null) {
            if (TextUtils.isEmpty(c4245cc.mo46818f())) {
                this.f53329b.setVisibility(8);
            } else {
                this.f53329b.setTypeface(null, 0);
                this.f53329b.setVisibility(0);
                this.f53329b.setText(c4245cc.mo46818f());
                this.f53329b.setTextColor(c4245cc.mo46819g());
                if (c4245cc.mo46825p()) {
                    this.f53329b.setTypeface(null, 1);
                }
            }
        }
        if (this.f53330c != null) {
            if (c4245cc.mo46574h() > 0) {
                this.f53330c.setImageResource(c4245cc.mo46574h());
                this.f53330c.setColorFilter(c4245cc.m46820i());
                this.f53330c.setVisibility(0);
            } else {
                this.f53330c.setVisibility(8);
            }
        }
        if (this.f53331d != null) {
            if (c4245cc.mo46572d() <= 0) {
                this.f53331d.setVisibility(8);
                return;
            }
            this.f53331d.setImageResource(c4245cc.mo46572d());
            this.f53331d.setColorFilter(c4245cc.mo46573e());
            this.f53331d.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: b */
    public C4245cc m46536b() {
        return this.f53332e;
    }
}
