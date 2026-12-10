package com.applovin.impl;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.C5388R;

/* JADX INFO: renamed from: com.applovin.impl.bg */
/* JADX INFO: loaded from: classes4.dex */
public class C4213bg extends C4245cc {

    /* JADX INFO: renamed from: n */
    private final C4507je f53341n;

    /* JADX INFO: renamed from: o */
    private final Context f53342o;

    public C4213bg(C4507je c4507je, Context context) {
        super(C4245cc.c.DETAIL);
        this.f53341n = c4507je;
        this.f53342o = context;
        this.f53577c = m46570t();
        this.f53578d = m46569s();
    }

    /* JADX INFO: renamed from: q */
    private SpannedString m46568q() {
        if (!this.f53341n.m49016A()) {
            return StringUtils.createListItemDetailSpannedString("Adapter Missing", -65536);
        }
        if (TextUtils.isEmpty(this.f53341n.m49027c())) {
            return StringUtils.createListItemDetailSpannedString("Adapter Found", -16777216);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringUtils.createListItemDetailSubSpannedString("ADAPTER  ", -7829368));
        spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(this.f53341n.m49027c(), -16777216));
        if (this.f53341n.m49017B()) {
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSubSpannedString("  LATEST  ", Color.rgb(255, 127, 0)));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(this.f53341n.m49035k(), -16777216));
        }
        return new SpannedString(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: s */
    private SpannedString m46569s() {
        if (!mo46575o()) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) m46571u());
        spannableStringBuilder.append((CharSequence) new SpannableString("\n"));
        spannableStringBuilder.append((CharSequence) m46568q());
        if (this.f53341n.m49041q() == C4507je.a.INVALID_INTEGRATION) {
            spannableStringBuilder.append((CharSequence) new SpannableString("\n"));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString("Invalid Integration", -65536));
        }
        return new SpannedString(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: t */
    private SpannedString m46570t() {
        return StringUtils.createSpannedString(this.f53341n.m49031g(), mo46575o() ? -16777216 : -7829368, 18, 1);
    }

    /* JADX INFO: renamed from: u */
    private SpannedString m46571u() {
        if (!this.f53341n.m49020E()) {
            return StringUtils.createListItemDetailSpannedString("SDK Missing", -65536);
        }
        if (!StringUtils.isValidString(this.f53341n.m49040p())) {
            return StringUtils.createListItemDetailSpannedString(this.f53341n.m49016A() ? "Retrieving SDK Version..." : "SDK Found", -16777216);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringUtils.createListItemDetailSubSpannedString("SDK\t\t\t\t\t  ", -7829368));
        spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(this.f53341n.m49040p(), -16777216));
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
        return AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_disclosureButtonColor, this.f53342o);
    }

    @Override // com.applovin.impl.C4245cc
    /* JADX INFO: renamed from: h */
    public int mo46574h() {
        int iM49032h = this.f53341n.m49032h();
        return iM49032h > 0 ? iM49032h : C5388R.drawable.applovin_ic_mediation_placeholder;
    }

    @Override // com.applovin.impl.C4245cc
    /* JADX INFO: renamed from: o */
    public boolean mo46575o() {
        return this.f53341n.m49041q() != C4507je.a.MISSING;
    }

    /* JADX INFO: renamed from: r */
    public C4507je m46576r() {
        return this.f53341n;
    }

    public String toString() {
        return "MediatedNetworkListItemViewModel{text=" + ((Object) this.f53577c) + ", detailText=" + ((Object) this.f53578d) + ", network=" + this.f53341n + "}";
    }
}
