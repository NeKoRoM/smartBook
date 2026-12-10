package com.kursx.smartbook.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.LifecycleCoroutineScope;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.ViewModelLazy;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.json.C13832nb;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.ReaderActivity;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderVMEvent;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderViewModel;
import com.kursx.smartbook.search.SearchFragment;
import com.kursx.smartbook.search.databinding.FragmentSearchBinding;
import com.kursx.smartbook.search.p219vm.SearchVMEvent;
import com.kursx.smartbook.search.p219vm.SearchViewModel;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.UserBackgroundDrawer;
import com.kursx.smartbook.shared.extensions.ColorInt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u001b\u0010U\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u001b\u0010[\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010X\u001a\u0004\b^\u0010_¨\u0006a"}, m150671d2 = {"Lcom/kursx/smartbook/search/SearchFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "", "w0", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "h", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "k0", "()Lcom/kursx/smartbook/db/dao/BookmarksDao;", "setBookmarksDao", "(Lcom/kursx/smartbook/db/dao/BookmarksDao;)V", "bookmarksDao", "Lcom/kursx/smartbook/shared/preferences/Colors;", "i", "Lcom/kursx/smartbook/shared/preferences/Colors;", "l0", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/common/files/FilesManager;", "j", "Lcom/kursx/smartbook/common/files/FilesManager;", "n0", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/prefs/Preferences;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/prefs/Preferences;", "p0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/IFonts;", "l", "Lcom/kursx/smartbook/shared/IFonts;", "o0", "()Lcom/kursx/smartbook/shared/IFonts;", "setFonts", "(Lcom/kursx/smartbook/shared/IFonts;)V", "fonts", "Lcom/kursx/smartbook/shared/ABTesting;", "m", "Lcom/kursx/smartbook/shared/ABTesting;", "i0", "()Lcom/kursx/smartbook/shared/ABTesting;", "setAbTesting", "(Lcom/kursx/smartbook/shared/ABTesting;)V", "abTesting", "Lcom/kursx/smartbook/shared/routing/Router;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/routing/Router;", "getRouter", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/search/vm/SearchViewModel$Factory;", "o", "Lcom/kursx/smartbook/search/vm/SearchViewModel$Factory;", "m0", "()Lcom/kursx/smartbook/search/vm/SearchViewModel$Factory;", "setFactory", "(Lcom/kursx/smartbook/search/vm/SearchViewModel$Factory;)V", "factory", "Lcom/kursx/smartbook/search/SearchAdapter;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/search/SearchAdapter;", "adapter", "Lcom/kursx/smartbook/search/databinding/FragmentSearchBinding;", CampaignEx.JSON_KEY_AD_Q, "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "j0", "()Lcom/kursx/smartbook/search/databinding/FragmentSearchBinding;", "binding", "Lcom/kursx/smartbook/search/vm/SearchViewModel;", "r", "Lkotlin/Lazy;", "r0", "()Lcom/kursx/smartbook/search/vm/SearchViewModel;", "viewModel", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel;", "s", "q0", "()Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel;", "readerViewModel", "search_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class SearchFragment extends Hilt_SearchFragment {

    /* JADX INFO: renamed from: t */
    static final /* synthetic */ KProperty[] f114302t = {Reflection.m151775j(new PropertyReference1Impl(SearchFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/search/databinding/FragmentSearchBinding;", 0))};

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public BookmarksDao bookmarksDao;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public IFonts fonts;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public ABTesting abTesting;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public SearchViewModel.Factory factory;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private SearchAdapter adapter;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Lazy readerViewModel;

    public SearchFragment() {
        super(R.layout.f114292a);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<SearchFragment, FragmentSearchBinding>() { // from class: com.kursx.smartbook.search.SearchFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentSearchBinding.m105980a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        this.viewModel = LazyKt.m150666b(new Function0() { // from class: r0.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SearchFragment.m105958x0(this.f187587b);
            }
        });
        final Function0 function0 = null;
        this.readerViewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(ReaderViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.search.SearchFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.search.SearchFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                if (function1 != null && (creationExtras = (CreationExtras) function1.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.search.SearchFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.m151743i(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public final FragmentSearchBinding m105950j0() {
        return (FragmentSearchBinding) this.binding.getValue(this, f114302t[0]);
    }

    /* JADX INFO: renamed from: q0 */
    private final ReaderViewModel m105951q0() {
        return (ReaderViewModel) this.readerViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public final SearchViewModel m105952r0() {
        return (SearchViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final void m105953s0(SearchFragment searchFragment, View view) {
        searchFragment.m105950j0().f114363d.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public static final void m105954t0(SearchFragment searchFragment, View view) {
        searchFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public static final void m105955u0(SearchFragment searchFragment, CompoundButton compoundButton, boolean z2) {
        searchFragment.m105957w0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final Unit m105956v0(ChapterModel chapterModel, ReaderViewModel readerViewModel, SearchFragment searchFragment, String chapterPath, int i3) {
        Intrinsics.m151744j(chapterPath, "chapterPath");
        if (Intrinsics.m151739e(chapterPath, chapterModel.getBookmark().getChapterPath())) {
            readerViewModel.m108184l(new ReaderVMEvent.ScrollToPosition(i3));
            searchFragment.dismiss();
        } else {
            readerViewModel.m105774x0(searchFragment.m105960k0().mo101418m(chapterModel.getBookEntity().getFilename(), chapterPath, 0L).getId());
            LifecycleOwner viewLifecycleOwner = searchFragment.getViewLifecycleOwner();
            Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            LifecycleCoroutineScope lifecycleCoroutineScopeM31350a = LifecycleOwnerKt.m31350a(viewLifecycleOwner);
            final Flow effects = readerViewModel.getEffects();
            BuildersKt__Builders_commonKt.m158294d(lifecycleCoroutineScopeM31350a, Dispatchers.m158454b(), null, new C15306x7db51ed3(new Flow<ReaderViewModel.ReaderVMEffect>() { // from class: com.kursx.smartbook.search.SearchFragment$onViewCreated$lambda$8$$inlined$filter$1

                /* JADX INFO: renamed from: com.kursx.smartbook.search.SearchFragment$onViewCreated$lambda$8$$inlined$filter$1$2 */
                /* JADX INFO: loaded from: classes12.dex */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @SourceDebugExtension
                public static final class C153052<T> implements FlowCollector {

                    /* JADX INFO: renamed from: b */
                    final /* synthetic */ FlowCollector f114335b;

                    /* JADX INFO: renamed from: com.kursx.smartbook.search.SearchFragment$onViewCreated$lambda$8$$inlined$filter$1$2$1, reason: invalid class name */
                    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "com.kursx.smartbook.search.SearchFragment$onViewCreated$lambda$8$$inlined$filter$1$2", m151441f = "SearchFragment.kt", m151442l = {50}, m151443m = "emit")
                    public static final class AnonymousClass1 extends ContinuationImpl {

                        /* JADX INFO: renamed from: l */
                        /* synthetic */ Object f114336l;

                        /* JADX INFO: renamed from: m */
                        int f114337m;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.f114336l = obj;
                            this.f114337m |= Integer.MIN_VALUE;
                            return C153052.this.emit(null, this);
                        }
                    }

                    public C153052(FlowCollector flowCollector) {
                        this.f114335b = flowCollector;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i3 = anonymousClass1.f114337m;
                            if ((i3 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f114337m = i3 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f114336l;
                        Object objF = IntrinsicsKt.m151432f();
                        int i4 = anonymousClass1.f114337m;
                        if (i4 == 0) {
                            ResultKt.m150695b(obj2);
                            FlowCollector flowCollector = this.f114335b;
                            if (((ReaderViewModel.ReaderVMEffect) obj) instanceof ReaderViewModel.ReaderVMEffect.HideLoadingDialog) {
                                anonymousClass1.f114337m = 1;
                                if (flowCollector.emit(obj, anonymousClass1) == objF) {
                                    return objF;
                                }
                            }
                        } else {
                            if (i4 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj2);
                        }
                        return Unit.f175455a;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector flowCollector, Continuation continuation) {
                    Object objCollect = effects.collect(new C153052(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
                }
            }, null, readerViewModel, i3, searchFragment), 2, null);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public final void m105957w0() {
        SearchAdapter searchAdapter = this.adapter;
        if (searchAdapter == null) {
            Intrinsics.m151734B("adapter");
            searchAdapter = null;
        }
        searchAdapter.m105939j();
        EditText edit = m105950j0().f114363d;
        Intrinsics.m151743i(edit, "edit");
        String strM108775H = ViewExtensionsKt.m108775H(edit);
        if (strM108775H.length() == 0) {
            return;
        }
        m105952r0().m108184l(new SearchVMEvent.Start(strM108775H, m105950j0().f114364e.isChecked()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static final SearchViewModel m105958x0(SearchFragment searchFragment) {
        return searchFragment.m105962m0().mo99724a();
    }

    /* JADX INFO: renamed from: i0 */
    public final ABTesting m105959i0() {
        ABTesting aBTesting = this.abTesting;
        if (aBTesting != null) {
            return aBTesting;
        }
        Intrinsics.m151734B("abTesting");
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public final BookmarksDao m105960k0() {
        BookmarksDao bookmarksDao = this.bookmarksDao;
        if (bookmarksDao != null) {
            return bookmarksDao;
        }
        Intrinsics.m151734B("bookmarksDao");
        return null;
    }

    /* JADX INFO: renamed from: l0 */
    public final Colors m105961l0() {
        Colors colors = this.colors;
        if (colors != null) {
            return colors;
        }
        Intrinsics.m151734B("colors");
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    public final SearchViewModel.Factory m105962m0() {
        SearchViewModel.Factory factory = this.factory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("factory");
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    public final FilesManager m105963n0() {
        FilesManager filesManager = this.filesManager;
        if (filesManager != null) {
            return filesManager;
        }
        Intrinsics.m151734B("filesManager");
        return null;
    }

    /* JADX INFO: renamed from: o0 */
    public final IFonts m105964o0() {
        IFonts iFonts = this.fonts;
        if (iFonts != null) {
            return iFonts;
        }
        Intrinsics.m151734B("fonts");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        final ChapterModel chapterModelM105771d0 = m105951q0().m105771d0();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.reader.ReaderActivity");
        final ReaderActivity readerActivity = (ReaderActivity) fragmentActivityRequireActivity;
        final Function0 function0 = null;
        final ReaderViewModel readerViewModel = (ReaderViewModel) new ViewModelLazy(Reflection.m151767b(ReaderViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.search.SearchFragment$onViewCreated$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return readerActivity.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.search.SearchFragment$onViewCreated$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return readerActivity.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.search.SearchFragment$onViewCreated$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? readerActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        }).getValue();
        LifecycleCoroutineScope lifecycleCoroutineScopeM31350a = LifecycleOwnerKt.m31350a(this);
        Flow uiState = readerViewModel.getUiState();
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f175698b;
        BuildersKt__Builders_commonKt.m158294d(lifecycleCoroutineScopeM31350a, emptyCoroutineContext, null, new SearchFragment$onViewCreated$$inlined$launchAndCollect$default$1(uiState, null, this, chapterModelM105771d0), 2, null);
        UserBackgroundDrawer.f118037a.m108581b(view, m105963n0(), m105965p0(), m105961l0());
        m105950j0().f114366g.setLayoutManager(new LinearLayoutManager(requireContext()));
        m105950j0().f114362c.setOnClickListener(new View.OnClickListener() { // from class: r0.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SearchFragment.m105953s0(this.f187588b, view2);
            }
        });
        m105950j0().f114361b.setOnClickListener(new View.OnClickListener() { // from class: r0.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SearchFragment.m105954t0(this.f187589b, view2);
            }
        });
        m105950j0().f114364e.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: r0.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                SearchFragment.m105955u0(this.f187590a, compoundButton, z2);
            }
        });
        CheckBox checkBox = m105950j0().f114364e;
        Colors colorsM105961l0 = m105961l0();
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        checkBox.setTextColor(colorsM105961l0.m108905j(contextRequireContext));
        ImageView back = m105950j0().f114361b;
        Intrinsics.m151743i(back, "back");
        Colors colorsM105961l1 = m105961l0();
        Context contextRequireContext2 = requireContext();
        Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
        ViewExtensionsKt.m108804y(back, ColorInt.m108714a(colorsM105961l1.m108905j(contextRequireContext2)));
        ImageView clear = m105950j0().f114362c;
        Intrinsics.m151743i(clear, "clear");
        Colors colorsM105961l2 = m105961l0();
        Context contextRequireContext3 = requireContext();
        Intrinsics.m151743i(contextRequireContext3, "requireContext(...)");
        ViewExtensionsKt.m108804y(clear, ColorInt.m108714a(colorsM105961l2.m108900d(contextRequireContext3)));
        EditText editText = m105950j0().f114363d;
        Colors colorsM105961l3 = m105961l0();
        Context contextRequireContext4 = requireContext();
        Intrinsics.m151743i(contextRequireContext4, "requireContext(...)");
        editText.setTextColor(colorsM105961l3.m108900d(contextRequireContext4));
        Colors colorsM105961l4 = m105961l0();
        Context contextRequireContext5 = requireContext();
        Intrinsics.m151743i(contextRequireContext5, "requireContext(...)");
        m105950j0().f114364e.setButtonTintList(ColorStateList.valueOf(colorsM105961l4.m108899c(contextRequireContext5)));
        EditText edit = m105950j0().f114363d;
        Intrinsics.m151743i(edit, "edit");
        edit.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.search.SearchFragment$onViewCreated$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                this.f114315b.m105957w0();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        Typeface typefaceMo107257b = m105964o0().mo107257b(chapterModelM105771d0.m101399a().getFrom());
        Colors colorsM105961l5 = m105961l0();
        Context contextRequireContext6 = requireContext();
        Intrinsics.m151743i(contextRequireContext6, "requireContext(...)");
        this.adapter = new SearchAdapter(new TextPreferences(typefaceMo107257b, Integer.valueOf(colorsM105961l5.m108900d(contextRequireContext6)), Float.valueOf(m105959i0().m108127j(chapterModelM105771d0.m101399a().getFrom()) * 0.8f)), m105961l0(), new Function2() { // from class: r0.f
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SearchFragment.m105956v0(chapterModelM105771d0, readerViewModel, this, (String) obj, ((Integer) obj2).intValue());
            }
        });
        ProgressBar progress = m105950j0().f114365f;
        Intrinsics.m151743i(progress, "progress");
        ViewExtensionsKt.m108795p(progress);
        RecyclerView recyclerView = m105950j0().f114366g;
        SearchAdapter searchAdapter = this.adapter;
        if (searchAdapter == null) {
            Intrinsics.m151734B("adapter");
            searchAdapter = null;
        }
        recyclerView.setAdapter(searchAdapter);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), emptyCoroutineContext, null, new SearchFragment$onViewCreated$$inlined$launchAndCollect$default$2(m105952r0().getEffects(), null, this), 2, null);
    }

    /* JADX INFO: renamed from: p0 */
    public final Preferences m105965p0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }
}
