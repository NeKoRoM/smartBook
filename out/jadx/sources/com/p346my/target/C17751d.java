package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.p346my.target.common.menu.MenuFactory;
import com.p346my.target.common.models.ImageData;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.d */
/* JADX INFO: loaded from: classes.dex */
public class C17751d {

    /* JADX INFO: renamed from: a */
    public final C17732c f127977a;

    /* JADX INFO: renamed from: b */
    public final C17785f f127978b;

    /* JADX INFO: renamed from: c */
    public final C17954o2.b f127979c;

    /* JADX INFO: renamed from: d */
    public final String f127980d;

    /* JADX INFO: renamed from: e */
    public final View.OnClickListener f127981e;

    /* JADX INFO: renamed from: f */
    public WeakReference f127982f;

    /* JADX INFO: renamed from: com.my.target.d$a */
    /* JADX INFO: loaded from: classes5.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo116641a(Context context);
    }

    public C17751d(C17732c c17732c, MenuFactory menuFactory, C17954o2.b bVar) {
        this.f127977a = c17732c;
        this.f127979c = bVar;
        if (c17732c == null) {
            this.f127978b = null;
            this.f127981e = null;
            this.f127980d = null;
            return;
        }
        List listM116541a = c17732c.m116541a();
        if (listM116541a == null || listM116541a.isEmpty()) {
            this.f127978b = null;
        } else {
            this.f127978b = C17785f.m116745a(listM116541a, menuFactory == null ? new C17821h1() : menuFactory);
        }
        this.f127980d = c17732c.m116543b();
        this.f127981e = new View.OnClickListener() { // from class: com.my.target.ob
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f128766b.m116638a(view);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static C17751d m116634a(C17732c c17732c) {
        return m116635a(c17732c, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static C17751d m116635a(C17732c c17732c, MenuFactory menuFactory, C17954o2.b bVar) {
        return new C17751d(c17732c, menuFactory, bVar);
    }

    /* JADX INFO: renamed from: a */
    public void m116636a() {
        C17785f c17785f = this.f127978b;
        if (c17785f != null) {
            c17785f.m116748a((a) null);
        }
        WeakReference weakReference = this.f127982f;
        C17836i c17836i = weakReference != null ? (C17836i) weakReference.get() : null;
        if (c17836i == null) {
            return;
        }
        C17732c c17732c = this.f127977a;
        if (c17732c != null) {
            C17954o2.m117510a(c17732c.m116544c(), c17836i);
        }
        m116639a(c17836i);
        this.f127982f.clear();
        this.f127982f = null;
    }

    /* JADX INFO: renamed from: a */
    public void m116637a(Context context) {
        C17785f c17785f = this.f127978b;
        if (c17785f != null) {
            if (c17785f.m116749b()) {
                return;
            }
            this.f127978b.m116747a(context);
        } else {
            String str = this.f127980d;
            if (str != null) {
                AbstractC17891l3.m117209a(str, context);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m116638a(View view) {
        m116637a(view.getContext());
    }

    /* JADX INFO: renamed from: a */
    public void m116639a(C17836i c17836i) {
        c17836i.setImageBitmap(null);
        c17836i.setImageDrawable(null);
        c17836i.setVisibility(8);
        c17836i.setOnClickListener(null);
    }

    /* JADX INFO: renamed from: a */
    public void m116640a(C17836i c17836i, a aVar) {
        if (this.f127977a == null) {
            m116639a(c17836i);
            return;
        }
        C17785f c17785f = this.f127978b;
        if (c17785f != null) {
            c17785f.m116748a(aVar);
        }
        this.f127982f = new WeakReference(c17836i);
        c17836i.setVisibility(0);
        c17836i.setOnClickListener(this.f127981e);
        if (c17836i.hasImage()) {
            return;
        }
        ImageData imageDataM116544c = this.f127977a.m116544c();
        Bitmap bitmap = imageDataM116544c.getBitmap();
        if (bitmap != null) {
            c17836i.setImageBitmap(bitmap);
        } else {
            C17954o2.m117511a(imageDataM116544c, c17836i, this.f127979c);
        }
    }
}
