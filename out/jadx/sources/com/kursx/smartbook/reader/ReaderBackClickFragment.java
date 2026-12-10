package com.kursx.smartbook.reader;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.databinding.DialogBackBinding;
import com.kursx.smartbook.reader.databinding.ItemBackBinding;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.UserBackgroundDrawer;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.RecyclerViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\t*\u0001A\b\u0007\u0018\u0000 E2\u00020\u0001:\u0003FGHB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003JQ\u0010\u000b\u001aD\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b \n*\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\t0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020=0<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006I"}, m150671d2 = {"Lcom/kursx/smartbook/reader/ReaderBackClickFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "f0", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "kotlin.jvm.PlatformType", "u0", "()Ljava/util/HashMap;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", C14170v8.h.f104159W, "e0", "(Ljava/lang/String;)V", "Lcom/kursx/smartbook/shared/routing/Router;", "h", "Lcom/kursx/smartbook/shared/routing/Router;", "k0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/preferences/Colors;", "i", "Lcom/kursx/smartbook/shared/preferences/Colors;", "h0", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/prefs/Preferences;", "j", "Lcom/kursx/smartbook/prefs/Preferences;", "j0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/common/files/FilesManager;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/common/files/FilesManager;", "i0", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/reader/databinding/DialogBackBinding;", "l", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "g0", "()Lcom/kursx/smartbook/reader/databinding/DialogBackBinding;", "binding", "", "Lcom/kursx/smartbook/reader/ReaderBackClickFragment$Item;", "m", "Ljava/util/List;", "data", "com/kursx/smartbook/reader/ReaderBackClickFragment$adapter$1", C13832nb.f102296q, "Lcom/kursx/smartbook/reader/ReaderBackClickFragment$adapter$1;", "adapter", "o", "Item", "Holder", "Companion", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class ReaderBackClickFragment extends Hilt_ReaderBackClickFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private List data;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ReaderBackClickFragment$adapter$1 adapter;

    /* JADX INFO: renamed from: p */
    static final /* synthetic */ KProperty[] f112975p = {Reflection.m151775j(new PropertyReference1Impl(ReaderBackClickFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/reader/databinding/DialogBackBinding;", 0))};

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/reader/ReaderBackClickFragment$Companion;", "", "<init>", "()V", "", "filename", "nameId", "", "", "path", "", "reversed", "Lcom/kursx/smartbook/reader/ReaderBackClickFragment;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)Lcom/kursx/smartbook/reader/ReaderBackClickFragment;", "REVERSED", "Ljava/lang/String;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ReaderBackClickFragment m105180a(String filename, String nameId, List path, boolean reversed) {
            Intrinsics.m151744j(filename, "filename");
            Intrinsics.m151744j(nameId, "nameId");
            Intrinsics.m151744j(path, "path");
            ReaderBackClickFragment readerBackClickFragment = new ReaderBackClickFragment();
            readerBackClickFragment.setArguments(BundleKt.m27422b(TuplesKt.m150704a("FILE_NAME", filename), TuplesKt.m150704a("BOOK_NAME_ID", nameId), TuplesKt.m150704a("CHAPTERS_PATH", ExtensionsKt.m108742n(path)), TuplesKt.m150704a("REVERSED", Boolean.valueOf(reversed))));
            return readerBackClickFragment;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/reader/ReaderBackClickFragment$Holder;", "Lcom/kursx/smartbook/shared/view/RecyclerViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/reader/databinding/ItemBackBinding;", "m", "Lcom/kursx/smartbook/reader/databinding/ItemBackBinding;", "f", "()Lcom/kursx/smartbook/reader/databinding/ItemBackBinding;", "binding", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Holder extends RecyclerViewHolder {

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private final ItemBackBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Holder(ViewGroup parent) {
            super(parent, R.layout.f112859e);
            Intrinsics.m151744j(parent, "parent");
            ItemBackBinding itemBackBindingM105422a = ItemBackBinding.m105422a(this.itemView);
            Intrinsics.m151743i(itemBackBindingM105422a, "bind(...)");
            this.binding = itemBackBindingM105422a;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final ItemBackBinding getBinding() {
            return this.binding;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Lcom/kursx/smartbook/reader/ReaderBackClickFragment$Item;", "", "", C14170v8.h.f104159W, "", "title", "image", "Lkotlin/Function0;", "", "action", "<init>", "(Ljava/lang/String;IILkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class Item {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final int title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final int image;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final Function0 action;

        public Item(String key, int i3, int i4, Function0 action) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(action, "action");
            this.key = key;
            this.title = i3;
            this.image = i4;
            this.action = action;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Function0 getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getImage() {
            return this.image;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m151739e(this.key, item.key) && this.title == item.title && this.image == item.image && Intrinsics.m151739e(this.action, item.action);
        }

        public int hashCode() {
            return (((((this.key.hashCode() * 31) + this.title) * 31) + this.image) * 31) + this.action.hashCode();
        }

        public String toString() {
            return "Item(key=" + this.key + ", title=" + this.title + ", image=" + this.image + ", action=" + this.action + ")";
        }
    }

    public ReaderBackClickFragment() {
        super(R.layout.f112856b);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<ReaderBackClickFragment, DialogBackBinding>() { // from class: com.kursx.smartbook.reader.ReaderBackClickFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return DialogBackBinding.m105416a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        this.adapter = new ReaderBackClickFragment$adapter$1(this);
    }

    /* JADX INFO: renamed from: f0 */
    private final void m105163f0() {
        FragmentManager supportFragmentManager = requireActivity().getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionM31024q = supportFragmentManager.m31024q();
        Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
        fragmentTransactionM31024q.mo30765r(this);
        fragmentTransactionM31024q.mo30758j();
    }

    /* JADX INFO: renamed from: g0 */
    private final DialogBackBinding m105164g0() {
        return (DialogBackBinding) this.binding.getValue(this, f112975p[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static final Unit m105165l0(ReaderBackClickFragment readerBackClickFragment) {
        readerBackClickFragment.m105175e0("chapters");
        ArrayList<Integer> integerArrayList = readerBackClickFragment.requireArguments().getIntegerArrayList("CHAPTERS_PATH");
        Intrinsics.m151741g(integerArrayList);
        String string = readerBackClickFragment.requireArguments().getString("FILE_NAME");
        Intrinsics.m151741g(string);
        Router.DefaultImpls.m108932a(readerBackClickFragment.m105179k0(), string, true, false, integerArrayList, null, 16, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final Unit m105166m0() {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final Unit m105167n0(ReaderBackClickFragment readerBackClickFragment) {
        readerBackClickFragment.m105163f0();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final Unit m105168o0(ReaderBackClickFragment readerBackClickFragment) {
        readerBackClickFragment.m105175e0("book_shelf");
        Router.DefaultImpls.m108934c(readerBackClickFragment.m105179k0(), DestinationActivity.Books.f117273b, null, true, false, null, 26, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final Unit m105169p0(ReaderBackClickFragment readerBackClickFragment) {
        readerBackClickFragment.m105175e0("to_the_main");
        Router.DefaultImpls.m108934c(readerBackClickFragment.m105179k0(), DestinationActivity.Main.f117282b, null, true, false, null, 26, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final Unit m105170q0(ReaderBackClickFragment readerBackClickFragment) {
        readerBackClickFragment.m105175e0("dictionary");
        Router.DefaultImpls.m108934c(readerBackClickFragment.m105179k0(), DestinationActivity.Dictionary.f117275b, null, false, false, null, 30, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final Unit m105171r0(ReaderBackClickFragment readerBackClickFragment) {
        readerBackClickFragment.m105175e0("translator");
        Router.DefaultImpls.m108934c(readerBackClickFragment.m105179k0(), DestinationActivity.ExternalTranslator.f117278b, null, false, false, null, 30, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final Unit m105172s0(ReaderBackClickFragment readerBackClickFragment) {
        readerBackClickFragment.m105175e0("statistics");
        String string = readerBackClickFragment.requireArguments().getString("FILE_NAME");
        Intrinsics.m151741g(string);
        String string2 = readerBackClickFragment.requireArguments().getString("BOOK_NAME_ID");
        Intrinsics.m151741g(string2);
        Router.DefaultImpls.m108935d(readerBackClickFragment.m105179k0(), new Router.BottomSheet.BookStatistics(string, string2), null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public static final Unit m105173t0(ReaderBackClickFragment readerBackClickFragment) {
        try {
            Result.Companion companion = Result.INSTANCE;
            readerBackClickFragment.requireActivity().finishAffinity();
            Result.m150685b(Unit.f175455a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m150685b(ResultKt.m150694a(th));
        }
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    /* JADX INFO: renamed from: u0 */
    private final HashMap m105174u0() {
        return (HashMap) new Gson().m87083n(m105178j0().m104947h(SBKey.READER_BACK_CLICKS.f112651c, JsonUtils.EMPTY_JSON), new TypeToken<HashMap<String, Integer>>() { // from class: com.kursx.smartbook.reader.ReaderBackClickFragment$order$1
        }.m87432d());
    }

    /* JADX INFO: renamed from: e0 */
    public final void m105175e0(String key) {
        Intrinsics.m151744j(key, "key");
        Preferences preferencesM105178j0 = m105178j0();
        SBKey.READER_BACK_CLICKS reader_back_clicks = SBKey.READER_BACK_CLICKS.f112651c;
        Gson gson = new Gson();
        HashMap mapM105174u0 = m105174u0();
        Intrinsics.m151741g(mapM105174u0);
        Integer num = (Integer) mapM105174u0.get(key);
        mapM105174u0.put(key, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        Unit unit = Unit.f175455a;
        String strM87090v = gson.m87090v(mapM105174u0);
        Intrinsics.m151743i(strM87090v, "toJson(...)");
        preferencesM105178j0.m104931C(reader_back_clicks, strM87090v);
        m105163f0();
    }

    /* JADX INFO: renamed from: h0 */
    public final Colors m105176h0() {
        Colors colors = this.colors;
        if (colors != null) {
            return colors;
        }
        Intrinsics.m151734B("colors");
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    public final FilesManager m105177i0() {
        FilesManager filesManager = this.filesManager;
        if (filesManager != null) {
            return filesManager;
        }
        Intrinsics.m151734B("filesManager");
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public final Preferences m105178j0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public final Router m105179k0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        CardView cardView = m105164g0().f113320b;
        Colors colorsM105176h0 = m105176h0();
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        cardView.setCardBackgroundColor(colorsM105176h0.m108902g(contextRequireContext));
        m105164g0().f113321c.setLayoutManager(new LinearLayoutManager(requireContext()));
        UserBackgroundDrawer userBackgroundDrawer = UserBackgroundDrawer.f118037a;
        CardView card = m105164g0().f113320b;
        Intrinsics.m151743i(card, "card");
        userBackgroundDrawer.m108581b(card, m105177i0(), m105178j0(), m105176h0());
        final HashMap mapM105174u0 = m105174u0();
        this.data = CollectionsKt.m151107U0(CollectionsKt.m151107U0(CollectionsKt.m151116d1(CollectionsKt.m151045q(new Item("chapters", com.kursx.smartbook.shared.R.string.f117639U, R.drawable.f112781c, new Function0() { // from class: com.kursx.smartbook.reader.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderBackClickFragment.m105165l0(this.f114173b);
            }
        }), new Item("", com.kursx.smartbook.shared.R.string.f117559L0, 0, new Function0() { // from class: com.kursx.smartbook.reader.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderBackClickFragment.m105166m0();
            }
        }), new Item("book_shelf", com.kursx.smartbook.shared.R.string.f117531I, R.drawable.f112780b, new Function0() { // from class: com.kursx.smartbook.reader.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderBackClickFragment.m105168o0(this.f114174b);
            }
        }), new Item("to_the_main", com.kursx.smartbook.shared.R.string.f117804l7, R.drawable.f112784f, new Function0() { // from class: com.kursx.smartbook.reader.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderBackClickFragment.m105169p0(this.f114175b);
            }
        }), new Item("dictionary", com.kursx.smartbook.shared.R.string.f117923z0, R.drawable.f112782d, new Function0() { // from class: com.kursx.smartbook.reader.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderBackClickFragment.m105170q0(this.f113017b);
            }
        }), new Item("translator", com.kursx.smartbook.shared.R.string.f117476B7, R.drawable.f112786h, new Function0() { // from class: com.kursx.smartbook.reader.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderBackClickFragment.m105171r0(this.f113061b);
            }
        }), new Item("statistics", com.kursx.smartbook.shared.R.string.f117893v6, R.drawable.f112785g, new Function0() { // from class: com.kursx.smartbook.reader.c0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderBackClickFragment.m105172s0(this.f113067b);
            }
        })), new Comparator() { // from class: com.kursx.smartbook.reader.ReaderBackClickFragment$onViewCreated$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Integer num = (Integer) mapM105174u0.get(((ReaderBackClickFragment.Item) obj2).getKey());
                Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
                Integer num2 = (Integer) mapM105174u0.get(((ReaderBackClickFragment.Item) obj).getKey());
                return ComparisonsKt.m151394d(numValueOf, Integer.valueOf(num2 != null ? num2.intValue() : 0));
            }
        }), new Item("exit", com.kursx.smartbook.shared.R.string.f117595P0, R.drawable.f112783e, new Function0() { // from class: com.kursx.smartbook.reader.d0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderBackClickFragment.m105173t0(this.f113317b);
            }
        })), new Item(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, com.kursx.smartbook.shared.R.string.f117724d0, R.drawable.f112779a, new Function0() { // from class: com.kursx.smartbook.reader.e0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderBackClickFragment.m105167n0(this.f113341b);
            }
        }));
        if (requireArguments().getBoolean("REVERSED")) {
            List list = this.data;
            if (list == null) {
                Intrinsics.m151734B("data");
                list = null;
            }
            this.data = CollectionsKt.m151109W0(list);
        }
        m105164g0().f113321c.setAdapter(this.adapter);
    }
}
