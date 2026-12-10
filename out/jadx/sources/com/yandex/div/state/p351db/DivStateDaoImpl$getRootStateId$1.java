package com.yandex.div.state.p351db;

import android.database.Cursor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.p400io.CloseableKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "invoke"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
final class DivStateDaoImpl$getRootStateId$1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ DivStateDaoImpl f136401g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ String f136402h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Ref.ObjectRef f136403i;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168515invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168515invoke() {
        Cursor cursor = this.f136401g.writableDatabase.rawQuery("SELECT state_id FROM div_card_states WHERE card_id=? AND path='/'", new String[]{this.f136402h});
        Ref.ObjectRef objectRef = this.f136403i;
        DivStateDaoImpl divStateDaoImpl = this.f136401g;
        try {
            if (cursor.moveToNext()) {
                Intrinsics.m151743i(cursor, "cursor");
                objectRef.f175969b = divStateDaoImpl.m124245n(cursor);
            }
            Unit unit = Unit.f175455a;
            CloseableKt.m151481a(cursor, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursor, th);
                throw th2;
            }
        }
    }
}
