package com.p346my.target;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: renamed from: com.my.target.t1 */
/* JADX INFO: loaded from: classes.dex */
public class C18037t1 extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public final RelativeLayout f129152a;

    /* JADX INFO: renamed from: b */
    public final ImageView f129153b;

    /* JADX INFO: renamed from: c */
    public final ImageView f129154c;

    /* JADX INFO: renamed from: d */
    public final C17881ka f129155d;

    /* JADX INFO: renamed from: e */
    public final boolean f129156e;

    /* JADX INFO: renamed from: f */
    public final View.OnClickListener f129157f;

    /* JADX INFO: renamed from: com.my.target.t1$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final Context f129158a;

        public a(Context context) {
            this.f129158a = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://target.my.com/"));
                if (!(this.f129158a instanceof Activity)) {
                    intent.addFlags(DriveFile.MODE_READ_ONLY);
                }
                this.f129158a.startActivity(intent);
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("FooterView$GoToMyTargetClickListener: Error - " + th.getMessage());
            }
        }
    }

    public C18037t1(Context context, C17881ka c17881ka, boolean z2) {
        super(context);
        this.f129152a = new RelativeLayout(context);
        ImageView imageView = new ImageView(context);
        this.f129153b = imageView;
        C17881ka.m117172b(imageView, "logo_image");
        ImageView imageView2 = new ImageView(context);
        this.f129154c = imageView2;
        C17881ka.m117172b(imageView2, "store_image");
        this.f129155d = c17881ka;
        this.f129156e = z2;
        this.f129157f = new a(context);
    }

    /* JADX INFO: renamed from: a */
    public void m117949a() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12, -1);
        this.f129152a.setLayoutParams(layoutParams);
        this.f129153b.setImageBitmap(AbstractC17756d4.m116656a(getContext()));
        this.f129152a.addView(this.f129153b);
        this.f129152a.addView(this.f129154c);
        addView(this.f129152a);
    }

    /* JADX INFO: renamed from: a */
    public void m117950a(int i3, boolean z2) {
        int iM117183b;
        int iM117183b2;
        int iM117183b3;
        int iM117183b4;
        int iM117183b5;
        int iM117183b6;
        int iM117183b7;
        int i4 = i3 / 3;
        if (this.f129156e) {
            i4 = i3 / 5;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, i4);
        int iM117183b8 = this.f129155d.m117183b(24);
        C17881ka c17881ka = this.f129155d;
        if (z2) {
            iM117183b = c17881ka.m117183b(4);
            iM117183b2 = this.f129155d.m117183b(24);
            iM117183b3 = this.f129155d.m117183b(8);
        } else {
            iM117183b = c17881ka.m117183b(16);
            iM117183b2 = this.f129155d.m117183b(24);
            iM117183b3 = this.f129155d.m117183b(16);
        }
        layoutParams.setMargins(iM117183b8, iM117183b, iM117183b2, iM117183b3);
        layoutParams.addRule(15, -1);
        layoutParams.addRule(20);
        this.f129154c.setScaleType(ImageView.ScaleType.FIT_START);
        this.f129154c.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, i4);
        if (z2) {
            iM117183b4 = this.f129155d.m117183b(8);
            iM117183b5 = this.f129155d.m117183b(4);
            iM117183b6 = this.f129155d.m117183b(8);
            iM117183b7 = this.f129155d.m117183b(8);
        } else {
            iM117183b4 = this.f129155d.m117183b(24);
            iM117183b5 = this.f129155d.m117183b(16);
            iM117183b6 = this.f129155d.m117183b(24);
            iM117183b7 = this.f129155d.m117183b(16);
        }
        layoutParams2.setMargins(iM117183b4, iM117183b5, iM117183b6, iM117183b7);
        layoutParams2.addRule(15, -1);
        layoutParams2.addRule(21);
        this.f129153b.setScaleType(ImageView.ScaleType.FIT_END);
        this.f129153b.setLayoutParams(layoutParams2);
        this.f129153b.setOnClickListener(this.f129157f);
    }
}
