package com.yandex.div.state.p351db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "invoke"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
final class DivStateDaoImpl$deleteAllExcept$1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ List f136393g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ DivStateDaoImpl f136394h;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168511invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168511invoke() {
        int size = this.f136393g.size();
        String[] strArr = new String[size];
        for (int i3 = 0; i3 < size; i3++) {
            strArr[i3] = "?";
        }
        String strM0 = ArraysKt.m150946M0(strArr, StringUtils.COMMA, null, null, 0, null, null, 62, null);
        DivStateDaoImpl divStateDaoImpl = this.f136394h;
        SQLiteDatabase sQLiteDatabase = divStateDaoImpl.writableDatabase;
        String str = String.format("DELETE FROM div_card_states WHERE card_id NOT IN (%s)", Arrays.copyOf(new Object[]{strM0}, 1));
        Intrinsics.m151743i(str, "format(this, *args)");
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(str, (String[]) this.f136393g.toArray(new String[0]));
        Intrinsics.m151743i(cursorRawQuery, "writableDatabase.rawQuer…  cardIds.toTypedArray())");
        divStateDaoImpl.m124242j(cursorRawQuery);
    }
}
