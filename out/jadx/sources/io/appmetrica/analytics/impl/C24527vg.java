package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.vg */
/* JADX INFO: loaded from: classes5.dex */
public final class C24527vg extends AbstractC24188ig {

    /* JADX INFO: renamed from: b */
    public final C23683Od f165874b;

    /* JADX INFO: renamed from: c */
    public final ProtobufStateStorage f165875c;

    /* JADX INFO: renamed from: d */
    public final C23456F2 f165876d;

    /* JADX INFO: renamed from: e */
    public final C24040d2 f165877e;

    /* JADX INFO: renamed from: f */
    public final C24591y2 f165878f;

    public C24527vg(C24123g5 c24123g5, C23683Od c23683Od) {
        this(c24123g5, c23683Od, C23762Rl.m144537a(C23814U1.class).m144573a(c24123g5.getContext()), new C23456F2(c24123g5.getContext()), new C24040d2(), new C24591y2(c24123g5.getContext()));
    }

    public C24527vg(C24123g5 c24123g5, C23683Od c23683Od, ProtobufStateStorage protobufStateStorage, C23456F2 c23456f2, C24040d2 c24040d2, C24591y2 c24591y2) {
        super(c24123g5);
        this.f165874b = c23683Od;
        this.f165875c = protobufStateStorage;
        this.f165876d = c23456f2;
        this.f165877e = c24040d2;
        this.f165878f = c24591y2;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NonNull C23794T5 c23794t5) {
        C24123g5 c24123g5 = this.f165063a;
        c24123g5.f164838b.toString();
        if (!c24123g5.f164858v.m145859c() || !c24123g5.m145186x()) {
            return false;
        }
        C23814U1 c23814u1 = (C23814U1) this.f165875c.read();
        List list = c23814u1.f163896a;
        C23432E2 c23432e2 = c23814u1.f163897b;
        C23456F2 c23456f2 = this.f165876d;
        c23456f2.getClass();
        C23814U1 c23814u2 = null;
        C23432E2 c23432e2M143971a = AndroidUtils.isApiAchieved(28) ? C23357B2.m143971a(c23456f2.f163217a, c23456f2.f163218b) : null;
        List list2 = c23814u1.f163898c;
        List list3 = (List) SystemServiceUtils.accessSystemServiceSafelyOrDefault(this.f165878f.f165978a, "getting available providers", "location manager", Collections.emptyList(), new C24565x2());
        C23683Od c23683Od = this.f165874b;
        Context context = this.f165063a.f164837a;
        c23683Od.getClass();
        ArrayList arrayListM145145a = new C24109fi(context, new SafePackageManager()).m145145a();
        if (CollectionUtils.areCollectionsEqual(arrayListM145145a, list)) {
            arrayListM145145a = null;
        }
        if (arrayListM145145a != null || !AbstractC24168hn.m145265a(c23432e2, c23432e2M143971a) || !CollectionUtils.areCollectionsEqual(list2, list3)) {
            if (arrayListM145145a != null) {
                list = arrayListM145145a;
            }
            c23814u2 = new C23814U1(list, c23432e2M143971a, list3);
        }
        if (c23814u2 != null) {
            C24181i9 c24181i9 = c24123g5.f164851o;
            C23794T5 c23794t5M144589a = C23794T5.m144589a(c23794t5, c23814u2.f163896a, c23814u2.f163897b, this.f165877e, c23814u2.f163898c);
            c24181i9.m145325a(c23794t5M144589a, C23832Uj.m144639a(c24181i9.f165040c.m144643b(c23794t5M144589a), c23794t5M144589a.f163866i));
            long jCurrentTimeSeconds = c24181i9.f165047j.currentTimeSeconds();
            c24181i9.f165049l = jCurrentTimeSeconds;
            c24181i9.f165038a.m145573a(jCurrentTimeSeconds).m145629b();
            this.f165875c.save(c23814u2);
            return false;
        }
        if (!c24123g5.m145162A()) {
            return false;
        }
        C24181i9 c24181i10 = c24123g5.f164851o;
        C23794T5 c23794t5M144589a2 = C23794T5.m144589a(c23794t5, c23814u1.f163896a, c23814u1.f163897b, this.f165877e, c23814u1.f163898c);
        c24181i10.m145325a(c23794t5M144589a2, C23832Uj.m144639a(c24181i10.f165040c.m144643b(c23794t5M144589a2), c23794t5M144589a2.f163866i));
        long jCurrentTimeSeconds2 = c24181i10.f165047j.currentTimeSeconds();
        c24181i10.f165049l = jCurrentTimeSeconds2;
        c24181i10.f165038a.m145573a(jCurrentTimeSeconds2).m145629b();
        return false;
    }
}
