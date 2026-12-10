package com.kursx.smartbook.translation;

import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14330zk;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.DirectionValidator;
import com.kursx.smartbook.server.EmptyValidator;
import com.kursx.smartbook.server.NonTranslatableWordValidator;
import com.kursx.smartbook.server.NotWordTextValidator;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.SingleShotTranslator;
import com.kursx.smartbook.server.TextTranslationInspectionException;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.server.TranslatorImageDirtyHack;
import com.kursx.smartbook.server.WrongTextValidator;
import com.kursx.smartbook.server.google.GoogleWordTranslator;
import com.kursx.smartbook.server.oxford.OxfordTranslator;
import com.kursx.smartbook.server.p220ai.AiTextTranslatorFactory;
import com.kursx.smartbook.server.p220ai.AiWordTranslatorFactory;
import com.kursx.smartbook.server.p220ai.claude.ClaudeTextTranslator;
import com.kursx.smartbook.server.p220ai.gpt.ChatGptTextTranslator;
import com.kursx.smartbook.server.p220ai.open.router.OpenRouterTextTranslator;
import com.kursx.smartbook.server.reverso.ReversoTranslator;
import com.kursx.smartbook.server.text.TextTranslationResponse;
import com.kursx.smartbook.server.text.deepl.DeeplTextTranslator;
import com.kursx.smartbook.server.usecase.OfflineTranslationResponseUseCase;
import com.kursx.smartbook.server.yandex.YandexWordTranslator;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.EncrDataImplKt;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 X2\u00020\u0001:\u0002\u009f\u0001Bû\u0001\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00102\u001a\u00020\u0010\u0012\u0006\u00104\u001a\u000203\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u00108\u001a\u000207\u0012\u0006\u0010:\u001a\u000209\u0012\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>JN\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010?2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010?2\u0006\u0010H\u001a\u00020GH\u0086@¢\u0006\u0004\bJ\u0010KJX\u0010O\u001a\u0004\u0018\u00010I2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\u0006\u0010H\u001a\u00020G2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010C2\b\b\u0002\u0010N\u001a\u00020M2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010?2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010?H\u0086@¢\u0006\u0004\bO\u0010PJb\u0010T\u001a\u0004\u0018\u00010I2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020R0Q2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\b\u0010F\u001a\u0004\u0018\u00010?2\b\u0010E\u001a\u0004\u0018\u00010?2\u0006\u0010H\u001a\u00020G2\b\b\u0002\u0010N\u001a\u00020M2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010CH\u0086@¢\u0006\u0004\bT\u0010UJF\u0010V\u001a\u0004\u0018\u00010I2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010C2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010?2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010?H\u0082@¢\u0006\u0004\bV\u0010WJ*\u0010X\u001a\u0004\u0018\u00010I2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\u0006\u0010L\u001a\u00020RH\u0082@¢\u0006\u0004\bX\u0010YJ\u001c\u0010[\u001a\u0004\u0018\u00010Z2\b\u0010L\u001a\u0004\u0018\u00010CH\u0082@¢\u0006\u0004\b[\u0010\\J&\u0010_\u001a\u0004\u0018\u00010Z2\b\u0010L\u001a\u0004\u0018\u00010C2\b\b\u0001\u0010^\u001a\u00020]H\u0082@¢\u0006\u0004\b_\u0010`R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0016\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0016\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0015\u00102\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010pR\u0016\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0016\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0016\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0016\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0016\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001d\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001¨\u0006¢\u0001²\u0006\u000e\u0010¡\u0001\u001a\u00030 \u00018\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/translation/TranslationManager;", "", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "offlineTranslationRepository", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "Lcom/kursx/smartbook/server/TranslateInspector;", "translateInspector", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encryptedPreferences", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/server/google/GoogleWordTranslator;", "googleWordTranslator", "Lcom/kursx/smartbook/server/ai/AiWordTranslatorFactory;", "aiWordTranslatorFactory", "Lcom/kursx/smartbook/server/ai/AiTextTranslatorFactory;", "aiTextTranslatorFactory", "Lcom/kursx/smartbook/server/yandex/YandexWordTranslator;", "yandexWordTranslator", "Lcom/kursx/smartbook/server/oxford/OxfordTranslator;", "oxfordTranslator", "Lcom/kursx/smartbook/server/reverso/ReversoTranslator;", "reversoTranslator", "Lcom/kursx/smartbook/shared/UpdatesManager;", "updatesManager", "Lcom/kursx/smartbook/server/TranslatorImageDirtyHack;", "translatorImageDirtyHack", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "textTranslationRepository", "Lcom/kursx/smartbook/server/SingleShotTranslator;", "singleShotTranslator", "Lcom/kursx/smartbook/server/usecase/OfflineTranslationResponseUseCase;", "offlineTranslationResponse", "Lcom/kursx/smartbook/translation/usecase/GoogleOfflineTranslator;", "googleOfflineTranslator", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "encrData", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/server/ai/gpt/ChatGptTextTranslator;", "chatGptTextTranslator", "Lcom/kursx/smartbook/server/ai/claude/ClaudeTextTranslator;", "claudeTextTranslator", "Lcom/kursx/smartbook/server/text/deepl/DeeplTextTranslator;", "deeplTextTranslator", "Lcom/kursx/smartbook/server/ai/open/router/OpenRouterTextTranslator;", "openRouterTextTranslator", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/server/TranslateInspector;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/server/google/GoogleWordTranslator;Lcom/kursx/smartbook/server/ai/AiWordTranslatorFactory;Lcom/kursx/smartbook/server/ai/AiTextTranslatorFactory;Lcom/kursx/smartbook/server/yandex/YandexWordTranslator;Lcom/kursx/smartbook/server/oxford/OxfordTranslator;Lcom/kursx/smartbook/server/reverso/ReversoTranslator;Lcom/kursx/smartbook/shared/UpdatesManager;Lcom/kursx/smartbook/server/TranslatorImageDirtyHack;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/database/repository/TextTranslationRepository;Lcom/kursx/smartbook/server/SingleShotTranslator;Lcom/kursx/smartbook/server/usecase/OfflineTranslationResponseUseCase;Lcom/kursx/smartbook/translation/usecase/GoogleOfflineTranslator;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/common/RemoteConfig;Lcom/kursx/smartbook/server/ai/gpt/ChatGptTextTranslator;Lcom/kursx/smartbook/server/ai/claude/ClaudeTextTranslator;Lcom/kursx/smartbook/server/text/deepl/DeeplTextTranslator;Lcom/kursx/smartbook/server/ai/open/router/OpenRouterTextTranslator;)V", "", "text", "Lcom/kursx/smartbook/entities/Direction;", "direction", "Landroidx/appcompat/widget/AppCompatImageView;", "translatorImage", "book", "context", "Lcom/kursx/smartbook/translation/TranslationType;", "translationType", "Lcom/kursx/smartbook/server/ServerTranslation;", "I", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Landroidx/appcompat/widget/AppCompatImageView;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/translation/TranslationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "translator", "", "temporary", "K", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lcom/kursx/smartbook/translation/TranslationType;Landroidx/appcompat/widget/AppCompatImageView;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/kursx/smartbook/entities/Translator;", "services", "M", "(Ljava/util/List;Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/translation/TranslationType;ZLandroidx/appcompat/widget/AppCompatImageView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "O", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Landroidx/appcompat/widget/AppCompatImageView;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "F", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lcom/kursx/smartbook/entities/Translator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Landroidx/appcompat/widget/AppCompatImageView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "logo", "H", "(Landroidx/appcompat/widget/AppCompatImageView;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/CoroutineScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "c", "Lcom/kursx/smartbook/server/Server;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/NetworkManager;", "e", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "f", "Lcom/kursx/smartbook/server/TranslateInspector;", "g", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "i", "Lcom/kursx/smartbook/shared/preferences/Colors;", "j", "Lcom/kursx/smartbook/shared/StringResource;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/server/google/GoogleWordTranslator;", "l", "Lcom/kursx/smartbook/server/ai/AiWordTranslatorFactory;", "m", "Lcom/kursx/smartbook/server/ai/AiTextTranslatorFactory;", C13832nb.f102296q, "Lcom/kursx/smartbook/server/yandex/YandexWordTranslator;", "o", "Lcom/kursx/smartbook/server/oxford/OxfordTranslator;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/server/reverso/ReversoTranslator;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/UpdatesManager;", "r", "Lcom/kursx/smartbook/server/TranslatorImageDirtyHack;", "s", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "t", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "u", "Lcom/kursx/smartbook/server/SingleShotTranslator;", "v", "Lcom/kursx/smartbook/server/usecase/OfflineTranslationResponseUseCase;", "w", "Lcom/kursx/smartbook/translation/usecase/GoogleOfflineTranslator;", "x", "Lcom/kursx/smartbook/shared/routing/Router;", "y", "z", "Lcom/kursx/smartbook/common/RemoteConfig;", "A", "Lcom/kursx/smartbook/server/ai/gpt/ChatGptTextTranslator;", "B", "Lcom/kursx/smartbook/server/ai/claude/ClaudeTextTranslator;", "C", "Lcom/kursx/smartbook/server/text/deepl/DeeplTextTranslator;", "D", "Lcom/kursx/smartbook/server/ai/open/router/OpenRouterTextTranslator;", "E", "Ljava/util/List;", "disabledTranslators", "Companion", "Lcom/kursx/smartbook/server/text/TranslateTextUseCase;", "translateTextUseCase", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TranslationManager {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final ChatGptTextTranslator chatGptTextTranslator;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final ClaudeTextTranslator claudeTextTranslator;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final DeeplTextTranslator deeplTextTranslator;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final OpenRouterTextTranslator openRouterTextTranslator;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final List disabledTranslators;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final OfflineTranslationRepository offlineTranslationRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final RecommendationsRepository recommendationsRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final TranslateInspector translateInspector;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final EncrDataImpl encryptedPreferences;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final GoogleWordTranslator googleWordTranslator;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final AiWordTranslatorFactory aiWordTranslatorFactory;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final AiTextTranslatorFactory aiTextTranslatorFactory;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final YandexWordTranslator yandexWordTranslator;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final OxfordTranslator oxfordTranslator;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final ReversoTranslator reversoTranslator;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final UpdatesManager updatesManager;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final TranslatorImageDirtyHack translatorImageDirtyHack;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final TextTranslationRepository textTranslationRepository;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final SingleShotTranslator singleShotTranslator;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final OfflineTranslationResponseUseCase offlineTranslationResponse;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final GoogleOfflineTranslator googleOfflineTranslator;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final RemoteConfig remoteConfig;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/translation/TranslationManager$Companion;", "", "<init>", "()V", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "", "Lcom/kursx/smartbook/server/NonTranslatableWordValidator;", "a", "(Lcom/kursx/smartbook/shared/StringResource;)[Lcom/kursx/smartbook/server/NonTranslatableWordValidator;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final NonTranslatableWordValidator[] m110147a(StringResource stringResource) {
            Intrinsics.m151744j(stringResource, "stringResource");
            return new NonTranslatableWordValidator[]{new EmptyValidator(), new WrongTextValidator(), new DirectionValidator(stringResource), new NotWordTextValidator()};
        }
    }

    public TranslationManager(CoroutineScope applicationScope, OfflineTranslationRepository offlineTranslationRepository, Server server, NetworkManager networkManager, RecommendationsRepository recommendationsRepository, TranslateInspector translateInspector, Preferences prefs, EncrDataImpl encryptedPreferences, Colors colors, StringResource stringResource, GoogleWordTranslator googleWordTranslator, AiWordTranslatorFactory aiWordTranslatorFactory, AiTextTranslatorFactory aiTextTranslatorFactory, YandexWordTranslator yandexWordTranslator, OxfordTranslator oxfordTranslator, ReversoTranslator reversoTranslator, UpdatesManager updatesManager, TranslatorImageDirtyHack translatorImageDirtyHack, PurchasesChecker purchasesChecker, TextTranslationRepository textTranslationRepository, SingleShotTranslator singleShotTranslator, OfflineTranslationResponseUseCase offlineTranslationResponse, GoogleOfflineTranslator googleOfflineTranslator, Router router, EncrDataImpl encrData, RemoteConfig remoteConfig, ChatGptTextTranslator chatGptTextTranslator, ClaudeTextTranslator claudeTextTranslator, DeeplTextTranslator deeplTextTranslator, OpenRouterTextTranslator openRouterTextTranslator) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(offlineTranslationRepository, "offlineTranslationRepository");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(translateInspector, "translateInspector");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(encryptedPreferences, "encryptedPreferences");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(googleWordTranslator, "googleWordTranslator");
        Intrinsics.m151744j(aiWordTranslatorFactory, "aiWordTranslatorFactory");
        Intrinsics.m151744j(aiTextTranslatorFactory, "aiTextTranslatorFactory");
        Intrinsics.m151744j(yandexWordTranslator, "yandexWordTranslator");
        Intrinsics.m151744j(oxfordTranslator, "oxfordTranslator");
        Intrinsics.m151744j(reversoTranslator, "reversoTranslator");
        Intrinsics.m151744j(updatesManager, "updatesManager");
        Intrinsics.m151744j(translatorImageDirtyHack, "translatorImageDirtyHack");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(textTranslationRepository, "textTranslationRepository");
        Intrinsics.m151744j(singleShotTranslator, "singleShotTranslator");
        Intrinsics.m151744j(offlineTranslationResponse, "offlineTranslationResponse");
        Intrinsics.m151744j(googleOfflineTranslator, "googleOfflineTranslator");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(chatGptTextTranslator, "chatGptTextTranslator");
        Intrinsics.m151744j(claudeTextTranslator, "claudeTextTranslator");
        Intrinsics.m151744j(deeplTextTranslator, "deeplTextTranslator");
        Intrinsics.m151744j(openRouterTextTranslator, "openRouterTextTranslator");
        this.applicationScope = applicationScope;
        this.offlineTranslationRepository = offlineTranslationRepository;
        this.server = server;
        this.networkManager = networkManager;
        this.recommendationsRepository = recommendationsRepository;
        this.translateInspector = translateInspector;
        this.prefs = prefs;
        this.encryptedPreferences = encryptedPreferences;
        this.colors = colors;
        this.stringResource = stringResource;
        this.googleWordTranslator = googleWordTranslator;
        this.aiWordTranslatorFactory = aiWordTranslatorFactory;
        this.aiTextTranslatorFactory = aiTextTranslatorFactory;
        this.yandexWordTranslator = yandexWordTranslator;
        this.oxfordTranslator = oxfordTranslator;
        this.reversoTranslator = reversoTranslator;
        this.updatesManager = updatesManager;
        this.translatorImageDirtyHack = translatorImageDirtyHack;
        this.purchasesChecker = purchasesChecker;
        this.textTranslationRepository = textTranslationRepository;
        this.singleShotTranslator = singleShotTranslator;
        this.offlineTranslationResponse = offlineTranslationResponse;
        this.googleOfflineTranslator = googleOfflineTranslator;
        this.router = router;
        this.encrData = encrData;
        this.remoteConfig = remoteConfig;
        this.chatGptTextTranslator = chatGptTextTranslator;
        this.claudeTextTranslator = claudeTextTranslator;
        this.deeplTextTranslator = deeplTextTranslator;
        this.openRouterTextTranslator = openRouterTextTranslator;
        List listO0 = StringsKt.m157995O0(prefs.m104946g(KeyValue.INSTANCE.m104901a()), new String[]{StringUtils.COMMA}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listO0.iterator();
        while (it.hasNext()) {
            Translator translatorM102628b = Translator.INSTANCE.m102628b((String) it.next());
            if (translatorM102628b != null) {
                arrayList.add(translatorM102628b);
            }
        }
        this.disabledTranslators = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F */
    public final Object m110111F(String str, Direction direction, Translator translator, Continuation continuation) {
        TranslationManager$checkOfflineTranslation$1 translationManager$checkOfflineTranslation$1;
        boolean zAfter;
        boolean z2;
        String subscriptionEnd;
        String email;
        if (continuation instanceof TranslationManager$checkOfflineTranslation$1) {
            translationManager$checkOfflineTranslation$1 = (TranslationManager$checkOfflineTranslation$1) continuation;
            int i3 = translationManager$checkOfflineTranslation$1.f119978p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                translationManager$checkOfflineTranslation$1.f119978p = i3 - Integer.MIN_VALUE;
            } else {
                translationManager$checkOfflineTranslation$1 = new TranslationManager$checkOfflineTranslation$1(this, continuation);
            }
        } else {
            translationManager$checkOfflineTranslation$1 = new TranslationManager$checkOfflineTranslation$1(this, continuation);
        }
        Object objMo2346z = translationManager$checkOfflineTranslation$1.f119976n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = translationManager$checkOfflineTranslation$1.f119978p;
        if (i4 == 0) {
            ResultKt.m150695b(objMo2346z);
            if (translator == TextTranslator.Text) {
                return null;
            }
            PurchasesChecker purchasesChecker = this.purchasesChecker;
            Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto = (UserDto) profile.getUser().getValue();
            if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                zAfter = false;
            } else {
                try {
                    zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                } catch (NumberFormatException e3) {
                    UserDto userDto2 = (UserDto) profile.getUser().getValue();
                    if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                        email = "email";
                    }
                    LoggerKt.m108355b(e3, email);
                    zAfter = false;
                }
            }
            if (!zAfter) {
                final Product product = Product.SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.TranslationManager$checkOfflineTranslation$$inlined$isSubscribed$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.TranslationManager$checkOfflineTranslation$$inlined$isSubscribed$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.TranslationManager$checkOfflineTranslation$$inlined$isSubscribed$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
                            z2 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.TranslationManager$checkOfflineTranslation$$inlined$isSubscribed$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue();
                        }
                    }
                }
            }
            if (!z2) {
                return null;
            }
            OfflineTranslationResponseUseCase offlineTranslationResponseUseCase = this.offlineTranslationResponse;
            translationManager$checkOfflineTranslation$1.f119974l = str;
            translationManager$checkOfflineTranslation$1.f119975m = translator;
            translationManager$checkOfflineTranslation$1.f119978p = 1;
            objMo2346z = offlineTranslationResponseUseCase.mo2346z(str, direction, translator, translationManager$checkOfflineTranslation$1);
            if (objMo2346z == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            translator = (Translator) translationManager$checkOfflineTranslation$1.f119975m;
            str = (String) translationManager$checkOfflineTranslation$1.f119974l;
            ResultKt.m150695b(objMo2346z);
        }
        TextTranslationResponse textTranslationResponse = (TextTranslationResponse) objMo2346z;
        if (textTranslationResponse != null) {
            return new ServerTranslation(str, translator.getId(), textTranslationResponse);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final Object m110112G(AppCompatImageView appCompatImageView, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158455c(), new TranslationManager$makeTranslatorInvisible$2(appCompatImageView, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public final Object m110113H(AppCompatImageView appCompatImageView, int i3, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158455c(), new TranslationManager$makeTranslatorVisible$2(appCompatImageView, i3, this, null), continuation);
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ Object m110116N(TranslationManager translationManager, List list, String str, Direction direction, String str2, String str3, TranslationType translationType, boolean z2, AppCompatImageView appCompatImageView, Continuation continuation, int i3, Object obj) {
        return translationManager.m110146M(list, str, direction, str2, str3, translationType, (i3 & 64) != 0 ? true : z2, (i3 & 128) != 0 ? null : appCompatImageView, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x00df  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:47:0x0103  */
    /* JADX WARN: Code duplicated, block: B:48:0x0115  */
    /* JADX WARN: Code duplicated, block: B:50:0x0121  */
    /* JADX WARN: Code duplicated, block: B:51:0x0132  */
    /* JADX WARN: Code duplicated, block: B:53:0x013f  */
    /* JADX WARN: Code duplicated, block: B:54:0x014c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0158  */
    /* JADX WARN: Code duplicated, block: B:57:0x0169  */
    /* JADX WARN: Code duplicated, block: B:60:0x0184 A[LOOP:1: B:58:0x017e->B:60:0x0184, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x0198  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:73:0x020d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x020e A[PHI: r0
      0x020e: PHI (r0v43 java.lang.Object) = (r0v39 java.lang.Object), (r0v1 java.lang.Object) binds: [B:72:0x020b, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01d3 A[SYNTHETIC] */
    /* JADX INFO: renamed from: O */
    public final Object m110117O(String str, Direction direction, AppCompatImageView appCompatImageView, String str2, String str3, Continuation continuation) {
        TranslationManager$translateWord$1 translationManager$translateWord$1;
        AppCompatImageView appCompatImageView2;
        String str4;
        String str5;
        TranslationManager translationManager;
        String str6;
        String str7;
        Direction direction2;
        String str8;
        AppCompatImageView appCompatImageView3;
        String str9;
        TranslationManager translationManager2;
        Direction direction3;
        String strM108272a;
        WordTranslator wordTranslator;
        WordTranslator wordTranslator2;
        WordTranslator wordTranslator3;
        WordTranslator wordTranslator4;
        WordTranslator wordTranslator5;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String str10 = str;
        Direction direction4 = direction;
        if (continuation instanceof TranslationManager$translateWord$1) {
            translationManager$translateWord$1 = (TranslationManager$translateWord$1) continuation;
            int i3 = translationManager$translateWord$1.f120059t;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                translationManager$translateWord$1.f120059t = i3 - Integer.MIN_VALUE;
            } else {
                translationManager$translateWord$1 = new TranslationManager$translateWord$1(this, continuation);
            }
        } else {
            translationManager$translateWord$1 = new TranslationManager$translateWord$1(this, continuation);
        }
        Object objM110116N = translationManager$translateWord$1.f120057r;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = translationManager$translateWord$1.f120059t;
        if (i4 != 0) {
            if (i4 == 1) {
                str7 = (String) translationManager$translateWord$1.f120056q;
                str8 = (String) translationManager$translateWord$1.f120055p;
                appCompatImageView2 = (AppCompatImageView) translationManager$translateWord$1.f120054o;
                direction2 = (Direction) translationManager$translateWord$1.f120053n;
                str6 = (String) translationManager$translateWord$1.f120052m;
                translationManager = (TranslationManager) translationManager$translateWord$1.f120051l;
                try {
                    ResultKt.m150695b(objM110116N);
                } catch (Throwable th) {
                    th = th;
                    String str11 = str6;
                    str5 = str7;
                    str10 = str11;
                    Direction direction5 = direction2;
                    str4 = str8;
                    direction4 = direction5;
                    Result.Companion companion = Result.INSTANCE;
                    Result.m150685b(ResultKt.m150694a(th));
                    appCompatImageView3 = appCompatImageView2;
                    str9 = str5;
                    translationManager2 = translationManager;
                    str6 = str10;
                    direction3 = direction4;
                    str8 = str4;
                }
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM110116N);
            }
            return objM110116N;
        }
        ResultKt.m150695b(objM110116N);
        this.recommendationsRepository.mo101625i(str10, direction.getFrom());
        try {
            Result.Companion companion2 = Result.INSTANCE;
            TranslateInspector translateInspector = this.translateInspector;
            translationManager$translateWord$1.f120051l = this;
            translationManager$translateWord$1.f120052m = str10;
            translationManager$translateWord$1.f120053n = direction4;
            appCompatImageView2 = appCompatImageView;
            try {
                translationManager$translateWord$1.f120054o = appCompatImageView2;
                str4 = str2;
                try {
                    translationManager$translateWord$1.f120055p = str4;
                    str5 = str3;
                    try {
                        translationManager$translateWord$1.f120056q = str5;
                        translationManager$translateWord$1.f120059t = 1;
                        if (translateInspector.m106126c(str10, direction4, translationManager$translateWord$1) == objF) {
                            return objF;
                        }
                        translationManager = this;
                        str6 = str10;
                        str7 = str5;
                        direction2 = direction4;
                        str8 = str4;
                    } catch (Throwable th2) {
                        th = th2;
                        translationManager = this;
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m150685b(ResultKt.m150694a(th));
                        appCompatImageView3 = appCompatImageView2;
                        str9 = str5;
                        translationManager2 = translationManager;
                        str6 = str10;
                        direction3 = direction4;
                        str8 = str4;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str5 = str3;
                    translationManager = this;
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m150685b(ResultKt.m150694a(th));
                    appCompatImageView3 = appCompatImageView2;
                    str9 = str5;
                    translationManager2 = translationManager;
                    str6 = str10;
                    direction3 = direction4;
                    str8 = str4;
                    strM108272a = EncrDataImplKt.m108272a(translationManager2.encryptedPreferences, translationManager2.purchasesChecker, translationManager2.prefs, translationManager2.remoteConfig);
                    wordTranslator = WordTranslator.Oxford;
                    if (Intrinsics.m151739e(strM108272a, wordTranslator.getId())) {
                        arrayList2 = CollectionsKt.m151036h(wordTranslator, WordTranslator.GoogleWord, WordTranslator.YandexWord, WordTranslator.Reverso);
                    } else {
                        wordTranslator2 = WordTranslator.Reverso;
                        if (Intrinsics.m151739e(strM108272a, wordTranslator2.getId())) {
                            arrayList2 = CollectionsKt.m151036h(wordTranslator2, WordTranslator.GoogleWord, WordTranslator.YandexWord);
                        } else {
                            wordTranslator3 = WordTranslator.YandexWord;
                            if (Intrinsics.m151739e(strM108272a, wordTranslator3.getId())) {
                                arrayList2 = CollectionsKt.m151036h(wordTranslator3, WordTranslator.GoogleWord, wordTranslator2);
                            } else {
                                wordTranslator4 = WordTranslator.GoogleWord;
                                if (Intrinsics.m151739e(strM108272a, wordTranslator4.getId())) {
                                    arrayList2 = CollectionsKt.m151036h(wordTranslator4, wordTranslator3, wordTranslator2);
                                } else {
                                    wordTranslator5 = WordTranslator.ChatGpt;
                                    if (Intrinsics.m151739e(strM108272a, wordTranslator5.getId())) {
                                        arrayList2 = CollectionsKt.m151036h(wordTranslator5, wordTranslator4, wordTranslator3, wordTranslator2);
                                    } else {
                                        LinkedHashSet linkedHashSetM102630d = Translator.INSTANCE.m102630d();
                                        arrayList = new ArrayList(CollectionsKt.m151055y(linkedHashSetM102630d, 10));
                                        it = linkedHashSetM102630d.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(((WordTranslator) it.next()).getId());
                                        }
                                        if (arrayList.contains(strM108272a)) {
                                            arrayList2 = CollectionsKt.m151036h(Translator.INSTANCE.m102627a(strM108272a), WordTranslator.GoogleWord, WordTranslator.Reverso, WordTranslator.YandexWord);
                                        } else {
                                            arrayList2 = new ArrayList();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    List listU0 = CollectionsKt.m151107U0(CollectionsKt.m151107U0(arrayList2, TextTranslator.Text), TextTranslator.Offline);
                    arrayList3 = new ArrayList();
                    for (Object obj : listU0) {
                        if (!translationManager2.disabledTranslators.contains((Translator) obj)) {
                            arrayList3.add(obj);
                        }
                    }
                    TranslationType translationType = TranslationType.Word;
                    translationManager$translateWord$1.f120051l = null;
                    translationManager$translateWord$1.f120052m = null;
                    translationManager$translateWord$1.f120053n = null;
                    translationManager$translateWord$1.f120054o = null;
                    translationManager$translateWord$1.f120055p = null;
                    translationManager$translateWord$1.f120056q = null;
                    translationManager$translateWord$1.f120059t = 2;
                    objM110116N = m110116N(translationManager2, arrayList3, str6, direction3, str9, str8, translationType, false, appCompatImageView3, translationManager$translateWord$1, 64, null);
                    if (objM110116N == objF) {
                        return objF;
                    }
                    return objM110116N;
                }
            } catch (Throwable th4) {
                th = th4;
                str4 = str2;
                str5 = str3;
                translationManager = this;
                Result.Companion companion5 = Result.INSTANCE;
                Result.m150685b(ResultKt.m150694a(th));
                appCompatImageView3 = appCompatImageView2;
                str9 = str5;
                translationManager2 = translationManager;
                str6 = str10;
                direction3 = direction4;
                str8 = str4;
                strM108272a = EncrDataImplKt.m108272a(translationManager2.encryptedPreferences, translationManager2.purchasesChecker, translationManager2.prefs, translationManager2.remoteConfig);
                wordTranslator = WordTranslator.Oxford;
                if (Intrinsics.m151739e(strM108272a, wordTranslator.getId())) {
                    arrayList2 = CollectionsKt.m151036h(wordTranslator, WordTranslator.GoogleWord, WordTranslator.YandexWord, WordTranslator.Reverso);
                } else {
                    wordTranslator2 = WordTranslator.Reverso;
                    if (Intrinsics.m151739e(strM108272a, wordTranslator2.getId())) {
                        arrayList2 = CollectionsKt.m151036h(wordTranslator2, WordTranslator.GoogleWord, WordTranslator.YandexWord);
                    } else {
                        wordTranslator3 = WordTranslator.YandexWord;
                        if (Intrinsics.m151739e(strM108272a, wordTranslator3.getId())) {
                            arrayList2 = CollectionsKt.m151036h(wordTranslator3, WordTranslator.GoogleWord, wordTranslator2);
                        } else {
                            wordTranslator4 = WordTranslator.GoogleWord;
                            if (Intrinsics.m151739e(strM108272a, wordTranslator4.getId())) {
                                arrayList2 = CollectionsKt.m151036h(wordTranslator4, wordTranslator3, wordTranslator2);
                            } else {
                                wordTranslator5 = WordTranslator.ChatGpt;
                                if (Intrinsics.m151739e(strM108272a, wordTranslator5.getId())) {
                                    arrayList2 = CollectionsKt.m151036h(wordTranslator5, wordTranslator4, wordTranslator3, wordTranslator2);
                                } else {
                                    LinkedHashSet linkedHashSetM102630d2 = Translator.INSTANCE.m102630d();
                                    arrayList = new ArrayList(CollectionsKt.m151055y(linkedHashSetM102630d2, 10));
                                    it = linkedHashSetM102630d2.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((WordTranslator) it.next()).getId());
                                    }
                                    if (arrayList.contains(strM108272a)) {
                                        arrayList2 = CollectionsKt.m151036h(Translator.INSTANCE.m102627a(strM108272a), WordTranslator.GoogleWord, WordTranslator.Reverso, WordTranslator.YandexWord);
                                    } else {
                                        arrayList2 = new ArrayList();
                                    }
                                }
                            }
                        }
                    }
                }
                List listU1 = CollectionsKt.m151107U0(CollectionsKt.m151107U0(arrayList2, TextTranslator.Text), TextTranslator.Offline);
                arrayList3 = new ArrayList();
                while (r0.hasNext()) {
                    if (!translationManager2.disabledTranslators.contains((Translator) obj)) {
                        arrayList3.add(obj);
                    }
                }
                TranslationType translationType2 = TranslationType.Word;
                translationManager$translateWord$1.f120051l = null;
                translationManager$translateWord$1.f120052m = null;
                translationManager$translateWord$1.f120053n = null;
                translationManager$translateWord$1.f120054o = null;
                translationManager$translateWord$1.f120055p = null;
                translationManager$translateWord$1.f120056q = null;
                translationManager$translateWord$1.f120059t = 2;
                objM110116N = m110116N(translationManager2, arrayList3, str6, direction3, str9, str8, translationType2, false, appCompatImageView3, translationManager$translateWord$1, 64, null);
                if (objM110116N == objF) {
                    return objF;
                }
                return objM110116N;
            }
        } catch (Throwable th5) {
            th = th5;
            appCompatImageView2 = appCompatImageView;
        }
        Result.m150685b(Unit.f175455a);
        str9 = str7;
        appCompatImageView3 = appCompatImageView2;
        translationManager2 = translationManager;
        direction3 = direction2;
        strM108272a = EncrDataImplKt.m108272a(translationManager2.encryptedPreferences, translationManager2.purchasesChecker, translationManager2.prefs, translationManager2.remoteConfig);
        wordTranslator = WordTranslator.Oxford;
        if (Intrinsics.m151739e(strM108272a, wordTranslator.getId())) {
            arrayList2 = CollectionsKt.m151036h(wordTranslator, WordTranslator.GoogleWord, WordTranslator.YandexWord, WordTranslator.Reverso);
        } else {
            wordTranslator2 = WordTranslator.Reverso;
            if (Intrinsics.m151739e(strM108272a, wordTranslator2.getId())) {
                arrayList2 = CollectionsKt.m151036h(wordTranslator2, WordTranslator.GoogleWord, WordTranslator.YandexWord);
            } else {
                wordTranslator3 = WordTranslator.YandexWord;
                if (Intrinsics.m151739e(strM108272a, wordTranslator3.getId())) {
                    arrayList2 = CollectionsKt.m151036h(wordTranslator3, WordTranslator.GoogleWord, wordTranslator2);
                } else {
                    wordTranslator4 = WordTranslator.GoogleWord;
                    if (Intrinsics.m151739e(strM108272a, wordTranslator4.getId())) {
                        arrayList2 = CollectionsKt.m151036h(wordTranslator4, wordTranslator3, wordTranslator2);
                    } else {
                        wordTranslator5 = WordTranslator.ChatGpt;
                        if (Intrinsics.m151739e(strM108272a, wordTranslator5.getId())) {
                            arrayList2 = CollectionsKt.m151036h(wordTranslator5, wordTranslator4, wordTranslator3, wordTranslator2);
                        } else {
                            LinkedHashSet linkedHashSetM102630d3 = Translator.INSTANCE.m102630d();
                            arrayList = new ArrayList(CollectionsKt.m151055y(linkedHashSetM102630d3, 10));
                            it = linkedHashSetM102630d3.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((WordTranslator) it.next()).getId());
                            }
                            if (arrayList.contains(strM108272a)) {
                                arrayList2 = CollectionsKt.m151036h(Translator.INSTANCE.m102627a(strM108272a), WordTranslator.GoogleWord, WordTranslator.Reverso, WordTranslator.YandexWord);
                            } else {
                                arrayList2 = new ArrayList();
                            }
                        }
                    }
                }
            }
        }
        List listU2 = CollectionsKt.m151107U0(CollectionsKt.m151107U0(arrayList2, TextTranslator.Text), TextTranslator.Offline);
        arrayList3 = new ArrayList();
        while (r0.hasNext()) {
            if (!translationManager2.disabledTranslators.contains((Translator) obj)) {
                arrayList3.add(obj);
            }
        }
        TranslationType translationType3 = TranslationType.Word;
        translationManager$translateWord$1.f120051l = null;
        translationManager$translateWord$1.f120052m = null;
        translationManager$translateWord$1.f120053n = null;
        translationManager$translateWord$1.f120054o = null;
        translationManager$translateWord$1.f120055p = null;
        translationManager$translateWord$1.f120056q = null;
        translationManager$translateWord$1.f120059t = 2;
        objM110116N = m110116N(translationManager2, arrayList3, str6, direction3, str9, str8, translationType3, false, appCompatImageView3, translationManager$translateWord$1, 64, null);
        if (objM110116N == objF) {
            return objF;
        }
        return objM110116N;
    }

    /* JADX INFO: renamed from: I */
    public final Object m110144I(String str, Direction direction, AppCompatImageView appCompatImageView, String str2, String str3, TranslationType translationType, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new TranslationManager$translate$2(translationType, this, str, direction, appCompatImageView, str2, str3, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0268  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:38:0x010e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0120  */
    /* JADX WARN: Code duplicated, block: B:42:0x0128  */
    /* JADX WARN: Code duplicated, block: B:55:0x0168  */
    /* JADX WARN: Code duplicated, block: B:57:0x016b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0182  */
    /* JADX WARN: Code duplicated, block: B:61:0x0199  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:69:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:70:0x01df  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:76:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:79:0x020a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:80:0x020d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0211  */
    /* JADX WARN: Code duplicated, block: B:83:0x0214  */
    /* JADX WARN: Code duplicated, block: B:85:0x0218  */
    /* JADX WARN: Code duplicated, block: B:86:0x021b  */
    /* JADX WARN: Code duplicated, block: B:88:0x021f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0222  */
    /* JADX WARN: Code duplicated, block: B:91:0x0226  */
    /* JADX WARN: Code duplicated, block: B:95:0x023e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0267 A[RETURN] */
    /* JADX INFO: renamed from: K */
    public final Object m110145K(String str, Direction direction, TranslationType translationType, AppCompatImageView appCompatImageView, boolean z2, String str2, String str3, Continuation continuation) {
        TranslationManager$translateText$1 translationManager$translateText$1;
        TranslationManager translationManager;
        TranslationType translationType2;
        AppCompatImageView appCompatImageView2;
        String str4;
        String str5;
        TranslationManager translationManager2;
        Direction direction2;
        boolean z3;
        String str6;
        LinkedHashSet linkedHashSet;
        Translator translatorM102627a;
        TextTranslator textTranslator;
        String strM108260p;
        Translator translatorM102627a2;
        PurchasesChecker purchasesChecker;
        UserDto userDto;
        boolean zAfter;
        boolean z4;
        final Product product;
        final EncrDataImpl encrDataImplMo108403b;
        final Product product2;
        final EncrDataImpl encrDataImplMo108403b2;
        final Product product3;
        final EncrDataImpl encrDataImplMo108403b3;
        final Product product4;
        final EncrDataImpl encrDataImplMo108403b4;
        String subscriptionEnd;
        String email;
        Iterable iterableQ;
        Object objM110146M;
        String strM108249d;
        Translator translatorM102627a3;
        List listQ;
        String str7 = str;
        if (continuation instanceof TranslationManager$translateText$1) {
            translationManager$translateText$1 = (TranslationManager$translateText$1) continuation;
            int i3 = translationManager$translateText$1.f120011v;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                translationManager$translateText$1.f120011v = i3 - Integer.MIN_VALUE;
            } else {
                translationManager$translateText$1 = new TranslationManager$translateText$1(this, continuation);
            }
        } else {
            translationManager$translateText$1 = new TranslationManager$translateText$1(this, continuation);
        }
        Object obj = translationManager$translateText$1.f120009t;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = translationManager$translateText$1.f120011v;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            for (NonTranslatableWordValidator nonTranslatableWordValidator : INSTANCE.m110147a(this.stringResource)) {
                if (nonTranslatableWordValidator.mo106049a(str7, direction.getFrom(), direction.getTo())) {
                    return new ServerTranslation(str7, nonTranslatableWordValidator.mo106050b(str7, direction.getFrom(), direction.getTo()));
                }
            }
            try {
                TranslateInspector translateInspector = this.translateInspector;
                translationManager$translateText$1.f120001l = this;
                translationManager$translateText$1.f120002m = str7;
                translationManager$translateText$1.f120003n = direction;
                translationManager$translateText$1.f120004o = translationType;
                translationManager$translateText$1.f120005p = appCompatImageView;
                translationManager$translateText$1.f120006q = str2;
                translationManager$translateText$1.f120007r = str3;
                translationManager$translateText$1.f120008s = z2;
                translationManager$translateText$1.f120011v = 1;
                if (translateInspector.m106126c(str7, direction, translationManager$translateText$1) == objF) {
                    return objF;
                }
                translationType2 = translationType;
                appCompatImageView2 = appCompatImageView;
                str4 = str2;
                str5 = str7;
                translationManager2 = this;
                direction2 = direction;
                z3 = z2;
                str6 = str3;
                if (ArraysKt.m150978h0(new TranslationType[]{TranslationType.Auto, TranslationType.Pronunciation}, translationType2)) {
                    strM108249d = translationManager2.encryptedPreferences.m108249d();
                    if (strM108249d != null) {
                        translatorM102627a3 = Translator.INSTANCE.m102627a(strM108249d);
                    } else {
                        translatorM102627a3 = null;
                    }
                    if (translatorM102627a3 != null) {
                        listQ = CollectionsKt.m151137o1(CollectionsKt.m151147t1(CollectionsKt.m151045q(translatorM102627a3, TextTranslator.Offline)));
                    } else {
                        listQ = CollectionsKt.m151045q(TextTranslator.Text, TextTranslator.Offline);
                    }
                    iterableQ = listQ;
                } else if (translationManager2.networkManager.m108359b()) {
                    linkedHashSet = new LinkedHashSet();
                    if (!Intrinsics.m151739e(str5, str6)) {
                        Translator.Companion companion = Translator.INSTANCE;
                        strM108260p = translationManager2.encryptedPreferences.m108260p();
                        if (strM108260p == null) {
                            strM108260p = translationManager2.encryptedPreferences.m108247A();
                        }
                        translatorM102627a2 = companion.m102627a(strM108260p);
                        if (translatorM102627a2 == TextTranslator.ChatGpt) {
                            translatorM102627a2 = WordTranslator.ChatGpt;
                        } else if (translatorM102627a2 == TextTranslator.Gemini) {
                            translatorM102627a2 = WordTranslator.Gemini;
                        } else if (translatorM102627a2 == TextTranslator.Meta) {
                            translatorM102627a2 = WordTranslator.Meta;
                        } else if (translatorM102627a2 == TextTranslator.Claude) {
                            translatorM102627a2 = WordTranslator.Claude;
                        } else if (translatorM102627a2 == TextTranslator.Mistral) {
                            translatorM102627a2 = WordTranslator.Mistral;
                        }
                        linkedHashSet.add(translatorM102627a2);
                    }
                    translatorM102627a = Translator.INSTANCE.m102627a(translationManager2.encryptedPreferences.m108247A());
                    linkedHashSet.add(translatorM102627a);
                    textTranslator = TextTranslator.Text;
                    if (translatorM102627a != textTranslator) {
                        linkedHashSet.add(textTranslator);
                    }
                    linkedHashSet.add(TextTranslator.Offline);
                    iterableQ = linkedHashSet;
                } else {
                    purchasesChecker = translationManager2.purchasesChecker;
                    Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    userDto = (UserDto) profile.getUser().getValue();
                    if (userDto != null) {
                        zAfter = false;
                    } else {
                        zAfter = false;
                    }
                    if (zAfter) {
                        z4 = true;
                    } else {
                        product = Product.SUBSCRIPTION;
                        encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.TranslationManager$translateText$$inlined$isSubscribed$1
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z4 = true;
                        } else {
                            product2 = Product.HALF_YEAR_SUBSCRIPTION;
                            encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.TranslationManager$translateText$$inlined$isSubscribed$2
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                z4 = true;
                            } else {
                                product3 = Product.YEAR_SUBSCRIPTION;
                                encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.TranslationManager$translateText$$inlined$isSubscribed$3
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker)).booleanValue()) {
                                    z4 = true;
                                } else {
                                    product4 = Product.YEAR_SUBSCRIPTION_1;
                                    encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.TranslationManager$translateText$$inlined$isSubscribed$4
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                                            return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker)).booleanValue()) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                }
                            }
                        }
                    }
                    if (z4) {
                        iterableQ = CollectionsKt.m151045q(TextTranslator.Text, TextTranslator.Offline);
                    } else {
                        linkedHashSet = new LinkedHashSet();
                        if (!Intrinsics.m151739e(str5, str6)) {
                            Translator.Companion companion2 = Translator.INSTANCE;
                            strM108260p = translationManager2.encryptedPreferences.m108260p();
                            if (strM108260p == null) {
                                strM108260p = translationManager2.encryptedPreferences.m108247A();
                            }
                            translatorM102627a2 = companion2.m102627a(strM108260p);
                            if (translatorM102627a2 == TextTranslator.ChatGpt) {
                                translatorM102627a2 = WordTranslator.ChatGpt;
                            } else if (translatorM102627a2 == TextTranslator.Gemini) {
                                translatorM102627a2 = WordTranslator.Gemini;
                            } else if (translatorM102627a2 == TextTranslator.Meta) {
                                translatorM102627a2 = WordTranslator.Meta;
                            } else if (translatorM102627a2 == TextTranslator.Claude) {
                                translatorM102627a2 = WordTranslator.Claude;
                            } else if (translatorM102627a2 == TextTranslator.Mistral) {
                                translatorM102627a2 = WordTranslator.Mistral;
                            }
                            linkedHashSet.add(translatorM102627a2);
                        }
                        translatorM102627a = Translator.INSTANCE.m102627a(translationManager2.encryptedPreferences.m108247A());
                        linkedHashSet.add(translatorM102627a);
                        textTranslator = TextTranslator.Text;
                        if (translatorM102627a != textTranslator) {
                            linkedHashSet.add(textTranslator);
                        }
                        linkedHashSet.add(TextTranslator.Offline);
                        iterableQ = linkedHashSet;
                    }
                }
                List listO1 = CollectionsKt.m151137o1(iterableQ);
                translationManager$translateText$1.f120001l = null;
                translationManager$translateText$1.f120002m = null;
                translationManager$translateText$1.f120003n = null;
                translationManager$translateText$1.f120004o = null;
                translationManager$translateText$1.f120005p = null;
                translationManager$translateText$1.f120006q = null;
                translationManager$translateText$1.f120007r = null;
                translationManager$translateText$1.f120011v = 2;
                objM110146M = translationManager2.m110146M(listO1, str5, direction2, str6, str4, translationType2, z3, appCompatImageView2, translationManager$translateText$1);
                if (objM110146M == objF) {
                    return objF;
                }
                return objM110146M;
            } catch (TextTranslationInspectionException unused) {
                translationManager = this;
                return new ServerTranslation(str7, translationManager.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117930z7, new Object[0]) + "\n\n" + translationManager.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117467A7, new Object[0]));
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            return obj;
        }
        boolean z5 = translationManager$translateText$1.f120008s;
        String str8 = (String) translationManager$translateText$1.f120007r;
        String str9 = (String) translationManager$translateText$1.f120006q;
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) translationManager$translateText$1.f120005p;
        TranslationType translationType3 = (TranslationType) translationManager$translateText$1.f120004o;
        direction2 = (Direction) translationManager$translateText$1.f120003n;
        String str10 = (String) translationManager$translateText$1.f120002m;
        translationManager = (TranslationManager) translationManager$translateText$1.f120001l;
        try {
            ResultKt.m150695b(obj);
            appCompatImageView2 = appCompatImageView3;
            translationType2 = translationType3;
            str5 = str10;
            str6 = str8;
            z3 = z5;
            str4 = str9;
            translationManager2 = translationManager;
            if (ArraysKt.m150978h0(new TranslationType[]{TranslationType.Auto, TranslationType.Pronunciation}, translationType2)) {
                strM108249d = translationManager2.encryptedPreferences.m108249d();
                if (strM108249d != null) {
                    translatorM102627a3 = Translator.INSTANCE.m102627a(strM108249d);
                } else {
                    translatorM102627a3 = null;
                }
                if (translatorM102627a3 != null) {
                    listQ = CollectionsKt.m151137o1(CollectionsKt.m151147t1(CollectionsKt.m151045q(translatorM102627a3, TextTranslator.Offline)));
                } else {
                    listQ = CollectionsKt.m151045q(TextTranslator.Text, TextTranslator.Offline);
                }
                iterableQ = listQ;
            } else if (translationManager2.networkManager.m108359b()) {
                purchasesChecker = translationManager2.purchasesChecker;
                Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                userDto = (UserDto) profile2.getUser().getValue();
                if (userDto != null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                    zAfter = false;
                } else {
                    try {
                        zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                    } catch (NumberFormatException e3) {
                        UserDto userDto2 = (UserDto) profile2.getUser().getValue();
                        if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                            email = "email";
                        }
                        LoggerKt.m108355b(e3, email);
                        zAfter = false;
                    }
                }
                if (zAfter) {
                    product = Product.SUBSCRIPTION;
                    encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.TranslationManager$translateText$$inlined$isSubscribed$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        product2 = Product.HALF_YEAR_SUBSCRIPTION;
                        encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.TranslationManager$translateText$$inlined$isSubscribed$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            product3 = Product.YEAR_SUBSCRIPTION;
                            encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.TranslationManager$translateText$$inlined$isSubscribed$3
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                product4 = Product.YEAR_SUBSCRIPTION_1;
                                encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.TranslationManager$translateText$$inlined$isSubscribed$4
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker)).booleanValue()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            } else {
                                z4 = true;
                            }
                        } else {
                            z4 = true;
                        }
                    } else {
                        z4 = true;
                    }
                } else {
                    z4 = true;
                }
                if (z4) {
                    iterableQ = CollectionsKt.m151045q(TextTranslator.Text, TextTranslator.Offline);
                } else {
                    linkedHashSet = new LinkedHashSet();
                    if (!Intrinsics.m151739e(str5, str6) && StringUtil.f107087a.m101064g(str5)) {
                        Translator.Companion companion3 = Translator.INSTANCE;
                        strM108260p = translationManager2.encryptedPreferences.m108260p();
                        if (strM108260p == null) {
                            strM108260p = translationManager2.encryptedPreferences.m108247A();
                        }
                        translatorM102627a2 = companion3.m102627a(strM108260p);
                        if (translatorM102627a2 == TextTranslator.ChatGpt) {
                            translatorM102627a2 = WordTranslator.ChatGpt;
                        } else if (translatorM102627a2 == TextTranslator.Gemini) {
                            translatorM102627a2 = WordTranslator.Gemini;
                        } else if (translatorM102627a2 == TextTranslator.Meta) {
                            translatorM102627a2 = WordTranslator.Meta;
                        } else if (translatorM102627a2 == TextTranslator.Claude) {
                            translatorM102627a2 = WordTranslator.Claude;
                        } else if (translatorM102627a2 == TextTranslator.Mistral) {
                            translatorM102627a2 = WordTranslator.Mistral;
                        }
                        linkedHashSet.add(translatorM102627a2);
                    }
                    translatorM102627a = Translator.INSTANCE.m102627a(translationManager2.encryptedPreferences.m108247A());
                    linkedHashSet.add(translatorM102627a);
                    textTranslator = TextTranslator.Text;
                    if (translatorM102627a != textTranslator) {
                        linkedHashSet.add(textTranslator);
                    }
                    linkedHashSet.add(TextTranslator.Offline);
                    iterableQ = linkedHashSet;
                }
            } else {
                linkedHashSet = new LinkedHashSet();
                if (!Intrinsics.m151739e(str5, str6)) {
                    Translator.Companion companion4 = Translator.INSTANCE;
                    strM108260p = translationManager2.encryptedPreferences.m108260p();
                    if (strM108260p == null) {
                        strM108260p = translationManager2.encryptedPreferences.m108247A();
                    }
                    translatorM102627a2 = companion4.m102627a(strM108260p);
                    if (translatorM102627a2 == TextTranslator.ChatGpt) {
                        translatorM102627a2 = WordTranslator.ChatGpt;
                    } else if (translatorM102627a2 == TextTranslator.Gemini) {
                        translatorM102627a2 = WordTranslator.Gemini;
                    } else if (translatorM102627a2 == TextTranslator.Meta) {
                        translatorM102627a2 = WordTranslator.Meta;
                    } else if (translatorM102627a2 == TextTranslator.Claude) {
                        translatorM102627a2 = WordTranslator.Claude;
                    } else if (translatorM102627a2 == TextTranslator.Mistral) {
                        translatorM102627a2 = WordTranslator.Mistral;
                    }
                    linkedHashSet.add(translatorM102627a2);
                }
                translatorM102627a = Translator.INSTANCE.m102627a(translationManager2.encryptedPreferences.m108247A());
                linkedHashSet.add(translatorM102627a);
                textTranslator = TextTranslator.Text;
                if (translatorM102627a != textTranslator) {
                    linkedHashSet.add(textTranslator);
                }
                linkedHashSet.add(TextTranslator.Offline);
                iterableQ = linkedHashSet;
            }
            List listO2 = CollectionsKt.m151137o1(iterableQ);
            translationManager$translateText$1.f120001l = null;
            translationManager$translateText$1.f120002m = null;
            translationManager$translateText$1.f120003n = null;
            translationManager$translateText$1.f120004o = null;
            translationManager$translateText$1.f120005p = null;
            translationManager$translateText$1.f120006q = null;
            translationManager$translateText$1.f120007r = null;
            translationManager$translateText$1.f120011v = 2;
            objM110146M = translationManager2.m110146M(listO2, str5, direction2, str6, str4, translationType2, z3, appCompatImageView2, translationManager$translateText$1);
            if (objM110146M == objF) {
                return objF;
            }
            return objM110146M;
        } catch (TextTranslationInspectionException unused2) {
            str7 = str10;
            return new ServerTranslation(str7, translationManager.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117930z7, new Object[0]) + "\n\n" + translationManager.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117467A7, new Object[0]));
        }
    }

    /* JADX INFO: renamed from: M */
    public final Object m110146M(List list, String str, Direction direction, String str2, String str3, TranslationType translationType, boolean z2, AppCompatImageView appCompatImageView, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new TranslationManager$translateWithServices$2(this, str, direction, list, appCompatImageView, str3, str2, translationType, z2, null), continuation);
    }
}
