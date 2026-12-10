package com.p346my.target;

import android.content.Context;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.i3 */
/* JADX INFO: loaded from: classes7.dex */
public class C17840i3 extends AbstractC18035t.a {

    /* JADX INFO: renamed from: b */
    public final int f128235b;

    public C17840i3(int i3) {
        this.f128235b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC18035t m116975a(int i3) {
        return new C17840i3(i3);
    }

    @Override // com.p346my.target.AbstractC18035t.a
    /* JADX INFO: renamed from: a */
    public Map mo116976a(C17853j c17853j, C18024s5 c18024s5, Context context) {
        Map mapMo116976a = super.mo116976a(c17853j, c18024s5, context);
        mapMo116976a.put(IronSourceConstants.EVENTS_DURATION, Integer.toString(this.f128235b));
        return mapMo116976a;
    }
}
