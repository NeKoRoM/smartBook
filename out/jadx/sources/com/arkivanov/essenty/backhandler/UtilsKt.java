package com.arkivanov.essenty.backhandler;

import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"", "Lcom/arkivanov/essenty/backhandler/BackCallback;", "a", "(Ljava/lang/Iterable;)Lcom/arkivanov/essenty/backhandler/BackCallback;", "back-handler_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class UtilsKt {
    /* JADX INFO: renamed from: a */
    public static final BackCallback m55112a(Iterable iterable) {
        Object objPrevious;
        Intrinsics.m151744j(iterable, "<this>");
        List listD1 = CollectionsKt.m151116d1(iterable, new Comparator() { // from class: com.arkivanov.essenty.backhandler.UtilsKt$findMostImportant$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d(Integer.valueOf(((BackCallback) obj).getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY java.lang.String()), Integer.valueOf(((BackCallback) obj2).getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY java.lang.String()));
            }
        });
        ListIterator listIterator = listD1.listIterator(listD1.size());
        while (listIterator.hasPrevious()) {
            objPrevious = listIterator.previous();
            if (((BackCallback) objPrevious).m55089d()) {
                return (BackCallback) objPrevious;
            }
        }
        objPrevious = null;
        return (BackCallback) objPrevious;
    }
}
