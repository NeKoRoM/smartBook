package com.yandex.div.state.p351db;

import android.database.Cursor;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.p400io.CloseableKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "invoke"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
final class DivStateDaoImpl$getStates$1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ DivStateDaoImpl f136404g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ String f136405h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ List f136406i;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168516invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168516invoke() {
        Cursor cursor = this.f136404g.writableDatabase.rawQuery("SELECT path, state_id FROM div_card_states WHERE card_id=?", new String[]{this.f136405h});
        List list = this.f136406i;
        DivStateDaoImpl divStateDaoImpl = this.f136404g;
        while (cursor.moveToNext()) {
            try {
                Intrinsics.m151743i(cursor, "cursor");
                String strM124243l = divStateDaoImpl.m124243l(cursor);
                Intrinsics.m151743i(strM124243l, "cursor.getPath()");
                String strM124244m = divStateDaoImpl.m124244m(cursor);
                Intrinsics.m151743i(strM124244m, "cursor.getStateId()");
                list.add(new PathToState(strM124243l, strM124244m));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(cursor, th);
                    throw th2;
                }
            }
        }
        Unit unit = Unit.f175455a;
        CloseableKt.m151481a(cursor, null);
    }
}
