package ru.yoomoney.sdk.auth.view;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.api.account.model.Service;
import ru.yoomoney.sdk.auth.utils.PicassoExtensionsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fJ\u0014\u0010\u0010\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/auth/view/ServicesAvatarView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "itemSize", "", "marginSize", "createImageView", "Landroid/widget/ImageView;", "setIcons", "", "drawables", "", "setServices", "services", "Lru/yoomoney/sdk/auth/api/account/model/Service;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ServicesAvatarView extends ConstraintLayout {
    private final int itemSize;
    private final int marginSize;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ServicesAvatarView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ServicesAvatarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m151744j(context, "context");
        int dimensionPixelSize = getResources().getDimensionPixelSize(C26106R.dimen.image_size_small);
        this.itemSize = dimensionPixelSize;
        this.marginSize = getResources().getDimensionPixelSize(C26106R.dimen.ym_spaceM);
        setLayoutParams(new ViewGroup.LayoutParams(-1, dimensionPixelSize));
    }

    public /* synthetic */ ServicesAvatarView(Context context, AttributeSet attributeSet, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet);
    }

    private final ImageView createImageView() {
        int iGenerateViewId = View.generateViewId();
        ImageView imageView = new ImageView(getContext());
        imageView.setId(iGenerateViewId);
        int i3 = this.itemSize;
        imageView.setLayoutParams(new ConstraintLayout.LayoutParams(i3, i3));
        addView(imageView);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.m26177p(this);
        constraintSet.m26181t(iGenerateViewId, 7, 0, 7, (getChildCount() - 1) * this.marginSize);
        constraintSet.m26180s(iGenerateViewId, 3, 0, 3);
        constraintSet.m26171i(this);
        return imageView;
    }

    public final void setIcons(@NotNull List<Integer> drawables) {
        Intrinsics.m151744j(drawables, "drawables");
        removeAllViews();
        Iterator it = CollectionsKt.m151109W0(drawables).iterator();
        while (it.hasNext()) {
            createImageView().setImageResource(((Number) it.next()).intValue());
        }
    }

    public final void setServices(@NotNull List<Service> services) {
        Intrinsics.m151744j(services, "services");
        removeAllViews();
        for (Service service : CollectionsKt.m151109W0(services)) {
            ImageView imageViewCreateImageView = createImageView();
            RequestCreator requestCreatorM119600j = Picasso.m119592h().m119600j(Uri.parse(service.getLogoUrl()));
            Intrinsics.m151743i(requestCreatorM119600j, "get().load(Uri.parse(service.logoUrl))");
            PicassoExtensionsKt.cropToCircle(requestCreatorM119600j).m119633d(imageViewCreateImageView);
        }
    }
}
