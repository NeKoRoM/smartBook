package com.kursx.smartbook.reader.span;

import android.widget.TextView;
import com.kursx.smartbook.shared.Splitter;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Landroid/widget/TextView;", "", "spanStart", "", "a", "(Landroid/widget/TextView;I)Ljava/lang/String;", "reader_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ReaderSpanKt {
    /* JADX INFO: renamed from: a */
    public static final String m105891a(TextView textView, int i3) {
        Intrinsics.m151744j(textView, "<this>");
        String strM108775H = ViewExtensionsKt.m108775H(textView);
        Splitter.Companion companion = Splitter.INSTANCE;
        List<String> listM108507d = companion.m108507d(strM108775H, Splitter.Companion.m108504c(companion, null, 1, null));
        for (String str : listM108507d) {
            if (StringsKt.m158035k0(strM108775H, str, 0, false, 6, null) + str.length() > i3) {
                return str;
            }
        }
        return (String) CollectionsKt.m151093G0(listM108507d);
    }
}
