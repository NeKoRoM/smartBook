package com.kursx.smartbook.reader.holder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import coil.Coil;
import coil.ImageLoader;
import coil.request.ErrorResult;
import coil.request.ImageRequest;
import coil.request.SuccessResult;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J,\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u00002\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0097@¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\f*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/ImageHolder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "", C14170v8.h.f104147L, "item", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "adapter", "", "f", "(ILjava/lang/Object;Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/widget/ImageView;", "", "bytes", "j", "(Landroid/widget/ImageView;[B)V", "l", "Landroid/widget/ImageView;", "i", "()Landroid/widget/ImageView;", "image", "Landroid/widget/TextView;", "m", "Landroid/widget/TextView;", "h", "()Landroid/widget/TextView;", "error", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class ImageHolder<T> extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ImageView image;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final TextView error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageHolder(ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f117456o, parent, false));
        Intrinsics.m151744j(parent, "parent");
        View viewFindViewById = this.itemView.findViewById(R.id.f117431o);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.image = (ImageView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f117428l);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        this.error = (TextView) viewFindViewById2;
    }

    /* JADX INFO: renamed from: g */
    static /* synthetic */ Object m105439g(ImageHolder imageHolder, int i3, Object obj, ReaderAdapter readerAdapter, Continuation continuation) {
        imageHolder.error.setText("");
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: f */
    public Object mo105437f(int i3, Object obj, ReaderAdapter readerAdapter, Continuation continuation) {
        return m105439g(this, i3, obj, readerAdapter, continuation);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final TextView getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final ImageView getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: j */
    public final void m105442j(final ImageView imageView, byte[] bytes) {
        Intrinsics.m151744j(imageView, "<this>");
        Intrinsics.m151744j(bytes, "bytes");
        if (bytes.length >= 122880) {
            imageView.getLayoutParams().width = this.itemView.getWidth();
            imageView.setAdjustViewBounds(true);
        } else {
            imageView.setAdjustViewBounds(false);
            imageView.getLayoutParams().width = -2;
        }
        ImageLoader imageLoaderM42789a = Coil.m42789a(imageView.getContext());
        ImageRequest.Builder builderM43219k = new ImageRequest.Builder(imageView.getContext()).m43215b(bytes).m43219k(imageView);
        builderM43219k.m43217d(new ImageRequest.Listener() { // from class: com.kursx.smartbook.reader.holder.ImageHolder$setBytes$lambda$2$$inlined$listener$default$1
            @Override // coil.request.ImageRequest.Listener
            public void onCancel(ImageRequest request) {
            }

            @Override // coil.request.ImageRequest.Listener
            public void onError(ImageRequest request, ErrorResult result) {
                ImageView imageView2 = imageView;
                Coil.m42789a(imageView2.getContext()).mo42823a(new ImageRequest.Builder(imageView2.getContext()).m43215b(Integer.valueOf(com.kursx.smartbook.reader.R.drawable.f112789k)).m43219k(imageView2).m43214a());
                Throwable throwable = result.getThrowable();
                if (throwable instanceof IllegalStateException) {
                    final String str = "BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.";
                    if (Intrinsics.m151739e(throwable.getMessage(), "BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.")) {
                        ImageView image = this.getImage();
                        final ImageView imageView3 = imageView;
                        image.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.holder.ImageHolder$setBytes$1$1$2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                Context context = imageView3.getContext();
                                Intrinsics.m151743i(context, "getContext(...)");
                                ContextExtensionsKt.m101034f(context, str, 0, 2, null);
                            }
                        });
                        return;
                    }
                }
                if (result.getThrowable() instanceof OutOfMemoryError) {
                    result.getThrowable().printStackTrace();
                } else {
                    LoggerKt.m108356c(new Exception("setBytes", result.getThrowable()), null, 2, null);
                }
            }

            @Override // coil.request.ImageRequest.Listener
            public void onStart(ImageRequest request) {
            }

            @Override // coil.request.ImageRequest.Listener
            public void onSuccess(ImageRequest request, SuccessResult result) {
            }
        });
        imageLoaderM42789a.mo42823a(builderM43219k.m43214a());
    }
}
