package com.yandex.div.core.view2.errors;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.Disposable;
import com.yandex.div2.DivData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0012¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0012¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003JW\u0010\u0019\u001a\u00020\u00182F\u0010\u0017\u001aB\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00040\u0010j\u0002`\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eRZ\u0010\"\u001aH\u0012D\u0012B\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00040\u0010j\u0002`\u00160\u001f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070#8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010$R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\u00118\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010$R\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070#8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\r\u0010$R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070#8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\b\u0010$R\u0016\u0010)\u001a\u00020'8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010(¨\u0006*"}, m150671d2 = {"Lcom/yandex/div/core/view2/errors/ErrorCollector;", "", "<init>", "()V", "", "g", "j", "", "e", "(Ljava/lang/Throwable;)V", "warning", "f", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/Iterator;", "c", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "errors", "warnings", "Lcom/yandex/div/core/view2/errors/ErrorObserver;", "observer", "Lcom/yandex/div/core/Disposable;", "h", "(Lkotlin/jvm/functions/Function2;)Lcom/yandex/div/core/Disposable;", "Lcom/yandex/div2/DivData;", "divData", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivData;)V", "", "a", "Ljava/util/Set;", "observers", "", "Ljava/util/List;", "runtimeErrors", "parsingErrors", "", "Z", "errorsAreValid", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class ErrorCollector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Set observers = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List runtimeErrors = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List parsingErrors = CollectionsKt.m151042n();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List warnings = new ArrayList();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private List errors = new ArrayList();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean errorsAreValid = true;

    /* JADX INFO: renamed from: g */
    private void m122374g() {
        this.errorsAreValid = false;
        if (this.observers.isEmpty()) {
            return;
        }
        m122376j();
        Iterator it = this.observers.iterator();
        while (it.hasNext()) {
            ((Function2) it.next()).invoke(this.errors, this.warnings);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m122375i(ErrorCollector this$0, Function2 observer) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(observer, "$observer");
        this$0.observers.remove(observer);
    }

    /* JADX INFO: renamed from: j */
    private void m122376j() {
        if (this.errorsAreValid) {
            return;
        }
        this.errors.clear();
        this.errors.addAll(this.parsingErrors);
        this.errors.addAll(this.runtimeErrors);
        this.errorsAreValid = true;
    }

    /* JADX INFO: renamed from: b */
    public void m122377b(DivData divData) {
        List listN;
        if (divData == null || (listN = divData.parsingErrors) == null) {
            listN = CollectionsKt.m151042n();
        }
        this.parsingErrors = listN;
        m122374g();
    }

    /* JADX INFO: renamed from: c */
    public void m122378c() {
        this.warnings.clear();
        this.runtimeErrors.clear();
        m122374g();
    }

    /* JADX INFO: renamed from: d */
    public Iterator m122379d() {
        return this.warnings.listIterator();
    }

    /* JADX INFO: renamed from: e */
    public void m122380e(Throwable e3) {
        Intrinsics.m151744j(e3, "e");
        this.runtimeErrors.add(e3);
        m122374g();
    }

    /* JADX INFO: renamed from: f */
    public void m122381f(Throwable warning) {
        Intrinsics.m151744j(warning, "warning");
        this.warnings.add(warning);
        m122374g();
    }

    /* JADX INFO: renamed from: h */
    public Disposable m122382h(final Function2 observer) {
        Intrinsics.m151744j(observer, "observer");
        this.observers.add(observer);
        m122376j();
        observer.invoke(this.errors, this.warnings);
        return new Disposable() { // from class: com.yandex.div.core.view2.errors.c
            @Override // com.yandex.div.core.Disposable, java.lang.AutoCloseable, java.io.Closeable
            public final void close() {
                ErrorCollector.m122375i(this.f134078b, observer);
            }
        };
    }
}
