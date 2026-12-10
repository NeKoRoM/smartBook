package com.kursx.smartbook.book.text;

import com.kursx.fb2.Annotation;
import com.kursx.fb2.FictionBook;
import com.kursx.fb2.Section;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/fb2/FictionBook;", "Ljava/util/ArrayList;", "Lcom/kursx/fb2/Section;", "a", "(Lcom/kursx/fb2/FictionBook;)Ljava/util/ArrayList;", "book-text_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Fb2BookTextProviderKt {
    /* JADX INFO: renamed from: a */
    public static final ArrayList m100329a(FictionBook fictionBook) {
        Intrinsics.m151744j(fictionBook, "<this>");
        ArrayList arrayList = new ArrayList(fictionBook.m99291c().m99281a());
        Annotation annotationM99321a = fictionBook.m99292e().m99285c().m99321a();
        if (annotationM99321a != null) {
            Section section = new Section();
            section.m99316l(annotationM99321a);
            Unit unit = Unit.f175455a;
            arrayList.add(0, section);
        }
        return arrayList;
    }
}
