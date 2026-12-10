package com.kursx.smartbook.shared;

import android.content.Context;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/shared/StringResourceImpl;", "Lcom/kursx/smartbook/shared/StringResource;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "id", "", "", "args", "", "invoke", "(I[Ljava/lang/Object;)Ljava/lang/String;", "a", "Landroid/content/Context;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StringResourceImpl implements StringResource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    public StringResourceImpl(Context context) {
        Intrinsics.m151744j(context, "context");
        this.context = context;
    }

    @Override // com.kursx.smartbook.shared.StringResource
    public String invoke(int id, Object... args) {
        Intrinsics.m151744j(args, "args");
        String string = this.context.getString(id);
        Intrinsics.m151743i(string, "getString(...)");
        if (args.length == 0) {
            return string;
        }
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        String str = String.format(string, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.m151743i(str, "format(...)");
        return str;
    }
}
