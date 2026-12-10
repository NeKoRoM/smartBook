package com.kursx.smartbook.reader.holder.fb2;

import android.view.View;
import android.view.ViewGroup;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.fb2.Binary;
import com.kursx.fb2.Image;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.reader.holder.ImageHolder;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.reader.provider.source.FB2ChapterTextProvider;
import com.kursx.smartbook.reader.provider.source.OldFb2ChapterTextProvider;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import io.appmetrica.analytics.BuildConfig;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ,\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/fb2/FB2ImageHolder;", "Lcom/kursx/smartbook/reader/holder/ImageHolder;", "Lcom/kursx/fb2/Image;", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "Lcom/kursx/fb2/Binary;", "", "showBinary", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V", "", C14170v8.h.f104147L, "item", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "adapter", "l", "(ILcom/kursx/fb2/Image;Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C13832nb.f102296q, "Lkotlin/jvm/functions/Function1;", "o", "Companion", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FB2ImageHolder extends ImageHolder<Image> {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Function1 showBinary;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/fb2/FB2ImageHolder$Companion;", "", "<init>", "()V", "Lcom/kursx/fb2/Binary;", BuildConfig.SDK_DEPENDENCY, "Lkotlin/Result;", "", "a", "(Lcom/kursx/fb2/Binary;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Object m105576a(Binary binary, Continuation continuation) {
            return BuildersKt.m158288g(Dispatchers.m158454b(), new FB2ImageHolder$Companion$binaryToBytes$2(binary, null), continuation);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FB2ImageHolder(ViewGroup parent, Function1 showBinary) {
        super(parent);
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(showBinary, "showBinary");
        this.showBinary = showBinary;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m105574m(FB2ImageHolder fB2ImageHolder, Binary binary, ReaderAdapter readerAdapter, int i3, View view) {
        fB2ImageHolder.showBinary.invoke(binary);
        readerAdapter.m105227i(i3);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:41:0x0107  */
    /* JADX WARN: Code duplicated, block: B:43:0x010b  */
    /* JADX WARN: Code duplicated, block: B:44:0x011d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.reader.holder.ImageHolder
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Object mo105437f(final int i3, Image image, final ReaderAdapter readerAdapter, Continuation continuation) {
        FB2ImageHolder$bind$1 fB2ImageHolder$bind$1;
        FB2ImageHolder fB2ImageHolder;
        String strJ;
        final Binary binary;
        final FB2ImageHolder fB2ImageHolder2;
        Result result;
        Object value;
        Throwable thM150688e;
        if (continuation instanceof FB2ImageHolder$bind$1) {
            fB2ImageHolder$bind$1 = (FB2ImageHolder$bind$1) continuation;
            int i4 = fB2ImageHolder$bind$1.f113567r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                fB2ImageHolder$bind$1.f113567r = i4 - Integer.MIN_VALUE;
            } else {
                fB2ImageHolder$bind$1 = new FB2ImageHolder$bind$1(this, continuation);
            }
        } else {
            fB2ImageHolder$bind$1 = new FB2ImageHolder$bind$1(this, continuation);
        }
        Object objM105576a = fB2ImageHolder$bind$1.f113565p;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = fB2ImageHolder$bind$1.f113567r;
        if (i5 != 0) {
            if (i5 == 1) {
                i3 = fB2ImageHolder$bind$1.f113564o;
                readerAdapter = (ReaderAdapter) fB2ImageHolder$bind$1.f113563n;
                image = (Image) fB2ImageHolder$bind$1.f113562m;
                fB2ImageHolder = (FB2ImageHolder) fB2ImageHolder$bind$1.f113561l;
                ResultKt.m150695b(objM105576a);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = fB2ImageHolder$bind$1.f113564o;
                binary = (Binary) fB2ImageHolder$bind$1.f113563n;
                readerAdapter = (ReaderAdapter) fB2ImageHolder$bind$1.f113562m;
                fB2ImageHolder2 = (FB2ImageHolder) fB2ImageHolder$bind$1.f113561l;
                ResultKt.m150695b(objM105576a);
            }
            result = (Result) objM105576a;
            if (result != null) {
                value = result.getValue();
                if (Result.m150691i(value)) {
                    fB2ImageHolder2.m105442j(fB2ImageHolder2.getImage(), (byte[]) value);
                    fB2ImageHolder2.getImage().setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.holder.fb2.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            FB2ImageHolder.m105574m(this.f113590b, binary, readerAdapter, i3, view);
                        }
                    });
                }
                thM150688e = Result.m150688e(value);
                if (thM150688e != null) {
                    if (thM150688e instanceof OutOfMemoryError) {
                        fB2ImageHolder2.getError().setText(ViewExtensionsKt.m108792m(fB2ImageHolder2).getString(R.string.f117709b5));
                    } else {
                        fB2ImageHolder2.getError().setText(thM150688e.getMessage());
                    }
                }
                Result.m150684a(value);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(objM105576a);
        fB2ImageHolder$bind$1.f113561l = this;
        fB2ImageHolder$bind$1.f113562m = image;
        fB2ImageHolder$bind$1.f113563n = readerAdapter;
        fB2ImageHolder$bind$1.f113564o = i3;
        fB2ImageHolder$bind$1.f113567r = 1;
        if (super.mo105437f(i3, image, readerAdapter, fB2ImageHolder$bind$1) == objF) {
            return objF;
        }
        fB2ImageHolder = this;
        String strM99298b = image.m99298b();
        if (strM99298b == null || (strJ = StringsKt.m157963J(strM99298b, "#", "", false, 4, null)) == null) {
            strJ = "";
        }
        if (readerAdapter.getReaderUIState().m105677v() instanceof OldFb2ChapterTextProvider) {
            ChapterTextProvider chapterTextProviderM105677v = readerAdapter.getReaderUIState().m105677v();
            Intrinsics.m151742h(chapterTextProviderM105677v, "null cannot be cast to non-null type com.kursx.smartbook.reader.provider.source.OldFb2ChapterTextProvider");
            binary = (Binary) ((OldFb2ChapterTextProvider) chapterTextProviderM105677v).getFb2().m99290b().get(strJ);
        } else {
            ChapterTextProvider chapterTextProviderM105677v2 = readerAdapter.getReaderUIState().m105677v();
            Intrinsics.m151742h(chapterTextProviderM105677v2, "null cannot be cast to non-null type com.kursx.smartbook.reader.provider.source.FB2ChapterTextProvider");
            binary = (Binary) ((FB2ChapterTextProvider) chapterTextProviderM105677v2).getFb2().m99290b().get(strJ);
        }
        if (binary != null) {
            Companion companion = INSTANCE;
            fB2ImageHolder$bind$1.f113561l = fB2ImageHolder;
            fB2ImageHolder$bind$1.f113562m = readerAdapter;
            fB2ImageHolder$bind$1.f113563n = binary;
            fB2ImageHolder$bind$1.f113564o = i3;
            fB2ImageHolder$bind$1.f113567r = 2;
            objM105576a = companion.m105576a(binary, fB2ImageHolder$bind$1);
            if (objM105576a == objF) {
                return objF;
            }
            fB2ImageHolder2 = fB2ImageHolder;
            result = (Result) objM105576a;
            if (result != null) {
                value = result.getValue();
                if (Result.m150691i(value)) {
                    fB2ImageHolder2.m105442j(fB2ImageHolder2.getImage(), (byte[]) value);
                    fB2ImageHolder2.getImage().setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.holder.fb2.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            FB2ImageHolder.m105574m(this.f113590b, binary, readerAdapter, i3, view);
                        }
                    });
                }
                thM150688e = Result.m150688e(value);
                if (thM150688e != null) {
                    if (thM150688e instanceof OutOfMemoryError) {
                        fB2ImageHolder2.getError().setText(ViewExtensionsKt.m108792m(fB2ImageHolder2).getString(R.string.f117709b5));
                    } else {
                        fB2ImageHolder2.getError().setText(thM150688e.getMessage());
                    }
                }
                Result.m150684a(value);
            }
        }
        return Unit.f175455a;
    }
}
