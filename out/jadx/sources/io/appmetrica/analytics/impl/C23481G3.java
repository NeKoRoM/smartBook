package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.G3 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23481G3 implements InterfaceC23435E5 {
    @Override // io.appmetrica.analytics.impl.InterfaceC23435E5, kotlin.jvm.functions.Function1
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, String> invoke(@NotNull ContentValues contentValues) {
        String asString = contentValues.getAsString("clids");
        HashMap mapM144928c = AbstractC23995bb.m144928c(asString);
        if (AbstractC23523Hl.m144227a(mapM144928c)) {
            return mapM144928c;
        }
        AbstractC24529vi.m145916a("Passed clids (" + asString + ") are invalid.", new Object[0]);
        return null;
    }
}
