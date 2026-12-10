package com.kursx.smartbook.reader.holder;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.fb2.Image;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import nl.siegmann.epublib.domain.EpubBook;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00022\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/EpubImageHolder;", "Lcom/kursx/smartbook/reader/holder/ImageHolder;", "Lcom/kursx/fb2/Image;", "Landroid/view/ViewGroup;", "parent", "Lnl/siegmann/epublib/domain/EpubBook;", "epubBook", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "", "showImage", "<init>", "(Landroid/view/ViewGroup;Lnl/siegmann/epublib/domain/EpubBook;Lkotlin/jvm/functions/Function1;)V", "", C14170v8.h.f104147L, "item", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "adapter", "m", "(ILcom/kursx/fb2/Image;Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C13832nb.f102296q, "Lnl/siegmann/epublib/domain/EpubBook;", "o", "Lkotlin/jvm/functions/Function1;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class EpubImageHolder extends ImageHolder<Image> {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final EpubBook epubBook;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Function1 showImage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpubImageHolder(ViewGroup parent, EpubBook epubBook, Function1 showImage) {
        super(parent);
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(epubBook, "epubBook");
        Intrinsics.m151744j(showImage, "showImage");
        this.epubBook = epubBook;
        this.showImage = showImage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m105436n(EpubImageHolder epubImageHolder, byte[] bArr, ReaderAdapter readerAdapter, int i3, View view) {
        try {
            Function1 function1 = epubImageHolder.showImage;
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            Intrinsics.m151743i(bitmapDecodeByteArray, "decodeByteArray(...)");
            function1.invoke(bitmapDecodeByteArray);
            readerAdapter.m105227i(i3);
        } catch (OutOfMemoryError e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.reader.holder.ImageHolder
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Object mo105437f(final int i3, Image image, ReaderAdapter readerAdapter, Continuation continuation) {
        EpubImageHolder$bind$1 epubImageHolder$bind$1;
        ReaderAdapter readerAdapter2;
        final EpubImageHolder epubImageHolder;
        final ReaderAdapter readerAdapter3;
        Object value;
        Throwable thM150688e;
        if (continuation instanceof EpubImageHolder$bind$1) {
            epubImageHolder$bind$1 = (EpubImageHolder$bind$1) continuation;
            int i4 = epubImageHolder$bind$1.f113358r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                epubImageHolder$bind$1.f113358r = i4 - Integer.MIN_VALUE;
            } else {
                epubImageHolder$bind$1 = new EpubImageHolder$bind$1(this, continuation);
            }
        } else {
            epubImageHolder$bind$1 = new EpubImageHolder$bind$1(this, continuation);
        }
        Object obj = epubImageHolder$bind$1.f113356p;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = epubImageHolder$bind$1.f113358r;
        if (i5 != 0) {
            if (i5 == 1) {
                i3 = epubImageHolder$bind$1.f113355o;
                ReaderAdapter readerAdapter4 = (ReaderAdapter) epubImageHolder$bind$1.f113354n;
                image = (Image) epubImageHolder$bind$1.f113353m;
                EpubImageHolder epubImageHolder2 = (EpubImageHolder) epubImageHolder$bind$1.f113352l;
                ResultKt.m150695b(obj);
                readerAdapter2 = readerAdapter4;
                epubImageHolder = epubImageHolder2;
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = epubImageHolder$bind$1.f113355o;
                readerAdapter3 = (ReaderAdapter) epubImageHolder$bind$1.f113353m;
                epubImageHolder = (EpubImageHolder) epubImageHolder$bind$1.f113352l;
                ResultKt.m150695b(obj);
            }
            value = ((Result) obj).getValue();
            if (Result.m150691i(value)) {
                final byte[] bArr = (byte[]) value;
                epubImageHolder.m105442j(epubImageHolder.getImage(), bArr);
                epubImageHolder.getImage().setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.holder.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EpubImageHolder.m105436n(this.f113549b, bArr, readerAdapter3, i3, view);
                    }
                });
            }
            thM150688e = Result.m150688e(value);
            if (thM150688e != null) {
                if (thM150688e instanceof Resources.NotFoundException) {
                    epubImageHolder.getError().setText(ViewExtensionsKt.m108792m(epubImageHolder).getString(R.string.f117685Z0));
                } else if (thM150688e instanceof OutOfMemoryError) {
                    epubImageHolder.getError().setText(ViewExtensionsKt.m108792m(epubImageHolder).getString(R.string.f117709b5));
                } else {
                    epubImageHolder.getError().setText(thM150688e.getMessage());
                }
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        epubImageHolder$bind$1.f113352l = this;
        epubImageHolder$bind$1.f113353m = image;
        epubImageHolder$bind$1.f113354n = readerAdapter;
        epubImageHolder$bind$1.f113355o = i3;
        epubImageHolder$bind$1.f113358r = 1;
        if (super.mo105437f(i3, image, readerAdapter, epubImageHolder$bind$1) == objF) {
            return objF;
        }
        readerAdapter2 = readerAdapter;
        epubImageHolder = this;
        CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
        EpubImageHolder$bind$result$1 epubImageHolder$bind$result$1 = new EpubImageHolder$bind$result$1(image, epubImageHolder, null);
        epubImageHolder$bind$1.f113352l = epubImageHolder;
        epubImageHolder$bind$1.f113353m = readerAdapter2;
        epubImageHolder$bind$1.f113354n = null;
        epubImageHolder$bind$1.f113355o = i3;
        epubImageHolder$bind$1.f113358r = 2;
        Object objM158288g = BuildersKt.m158288g(coroutineDispatcherM158454b, epubImageHolder$bind$result$1, epubImageHolder$bind$1);
        if (objM158288g == objF) {
            return objF;
        }
        ReaderAdapter readerAdapter5 = readerAdapter2;
        obj = objM158288g;
        readerAdapter3 = readerAdapter5;
        value = ((Result) obj).getValue();
        if (Result.m150691i(value)) {
            final byte[] bArr2 = (byte[]) value;
            epubImageHolder.m105442j(epubImageHolder.getImage(), bArr2);
            epubImageHolder.getImage().setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.holder.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EpubImageHolder.m105436n(this.f113549b, bArr2, readerAdapter3, i3, view);
                }
            });
        }
        thM150688e = Result.m150688e(value);
        if (thM150688e != null) {
            if (thM150688e instanceof Resources.NotFoundException) {
                epubImageHolder.getError().setText(ViewExtensionsKt.m108792m(epubImageHolder).getString(R.string.f117685Z0));
            } else if (thM150688e instanceof OutOfMemoryError) {
                epubImageHolder.getError().setText(ViewExtensionsKt.m108792m(epubImageHolder).getString(R.string.f117709b5));
            } else {
                epubImageHolder.getError().setText(thM150688e.getMessage());
            }
        }
        return Unit.f175455a;
    }
}
