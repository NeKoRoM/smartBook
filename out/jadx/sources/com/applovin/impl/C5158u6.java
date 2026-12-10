package com.applovin.impl;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import com.applovin.sdk.C5388R;

/* JADX INFO: renamed from: com.applovin.impl.u6 */
/* JADX INFO: loaded from: classes5.dex */
public class C5158u6 extends C4245cc {

    /* JADX INFO: renamed from: n */
    private final C5195v6 f59417n;

    /* JADX INFO: renamed from: o */
    private final Context f59418o;

    public C5158u6(C5195v6 c5195v6, Context context) {
        super(C4245cc.c.DETAIL);
        this.f59417n = c5195v6;
        this.f59418o = context;
        this.f53577c = m52845r();
        this.f53578d = m52844q();
    }

    /* JADX INFO: renamed from: q */
    private SpannedString m52844q() {
        return new SpannedString("Displayed " + AbstractC5325yp.m54205a(this.f59417n.m53118b(), true));
    }

    /* JADX INFO: renamed from: r */
    private SpannedString m52845r() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.f59417n.m53119c());
        spannableStringBuilder.append((CharSequence) " - ");
        spannableStringBuilder.append((CharSequence) this.f59417n.m53120d());
        return new SpannedString(spannableStringBuilder);
    }

    @Override // com.applovin.impl.C4245cc
    /* JADX INFO: renamed from: d */
    public int mo46572d() {
        return mo46575o() ? C5388R.drawable.applovin_ic_disclosure_arrow : super.mo46574h();
    }

    @Override // com.applovin.impl.C4245cc
    /* JADX INFO: renamed from: e */
    public int mo46573e() {
        return AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_disclosureButtonColor, this.f59418o);
    }

    @Override // com.applovin.impl.C4245cc
    /* JADX INFO: renamed from: o */
    public boolean mo46575o() {
        return true;
    }
}
