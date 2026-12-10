package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g7 */
/* JADX INFO: loaded from: classes7.dex */
public final class C24125g7 implements Converter {

    /* JADX INFO: renamed from: a */
    public final C24045d7 f164864a;

    /* JADX WARN: Multi-variable type inference failed */
    public C24125g7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C24125g7(@NotNull C24045d7 c24045d7) {
        this.f164864a = c24045d7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C24125g7(C24045d7 c24045d7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new C24045d7(null, 1, 0 == true ? 1 : 0) : c24045d7);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ContentValues fromModel(@NotNull C24098f7 c24098f7) {
        ContentValues contentValues = new ContentValues();
        Long l2 = c24098f7.f164774a;
        if (l2 != null) {
            contentValues.put("session_id", Long.valueOf(l2.longValue()));
        }
        EnumC23928Yj enumC23928Yj = c24098f7.f164775b;
        if (enumC23928Yj != null) {
            contentValues.put("session_type", Integer.valueOf(enumC23928Yj.f164227a));
        }
        Long l3 = c24098f7.f164776c;
        if (l3 != null) {
            contentValues.put("number_in_session", Long.valueOf(l3.longValue()));
        }
        EnumC23871Wa enumC23871Wa = c24098f7.f164777d;
        if (enumC23871Wa != null) {
            contentValues.put("type", Integer.valueOf(enumC23871Wa.f164071a));
        }
        Long l4 = c24098f7.f164778e;
        if (l4 != null) {
            contentValues.put("global_number", Long.valueOf(l4.longValue()));
        }
        Long l5 = c24098f7.f164779f;
        if (l5 != null) {
            contentValues.put("time", Long.valueOf(l5.longValue()));
        }
        C24045d7 c24045d7 = this.f164864a;
        contentValues.put("event_description", MessageNano.toByteArray(c24045d7.f164581a.fromModel(c24098f7.f164780g)));
        return contentValues;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24098f7 toModel(@NotNull ContentValues contentValues) {
        EnumC23928Yj enumC23928Yj;
        Long asLong = contentValues.getAsLong("session_id");
        Integer asInteger = contentValues.getAsInteger("session_type");
        if (asInteger != null) {
            int iIntValue = asInteger.intValue();
            enumC23928Yj = EnumC23928Yj.FOREGROUND;
            if (iIntValue != 0 && iIntValue == 1) {
                enumC23928Yj = EnumC23928Yj.BACKGROUND;
            }
        } else {
            enumC23928Yj = null;
        }
        Long asLong2 = contentValues.getAsLong("number_in_session");
        Integer asInteger2 = contentValues.getAsInteger("type");
        return new C24098f7(asLong, enumC23928Yj, asLong2, asInteger2 != null ? EnumC23871Wa.m144697a(asInteger2.intValue()) : null, contentValues.getAsLong("global_number"), contentValues.getAsLong("time"), this.f164864a.toModel(contentValues.getAsByteArray("event_description")));
    }
}
