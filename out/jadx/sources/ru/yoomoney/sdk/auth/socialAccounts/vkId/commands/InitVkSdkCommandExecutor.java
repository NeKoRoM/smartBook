package ru.yoomoney.sdk.auth.socialAccounts.vkId.commands;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.json.sdk.controller.InterfaceC14040f;
import com.vk.api.sdk.VK;
import com.vk.auth.main.VkClientAuthLibConfig;
import com.vk.auth.main.VkClientLibverifyInfo;
import com.vk.auth.main.VkClientUiInfo;
import com.vk.superapp.core.SuperappConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.model.TechnicalFailure;
import ru.yoomoney.sdk.auth.socialAccounts.vkId.domain.VkIdSdkParameters;
import ru.yoomoney.sdk.auth.socialAccounts.vkId.repository.VkIdRepository;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001f\u0010\n\u001a\u00028\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/vkId/commands/InitVkSdkCommandExecutor;", "ACTION", "", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/commands/CommandExecutor;", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/commands/InitVkSdkCommand;", "context", "Landroid/content/Context;", "vkIdRepository", "Lru/yoomoney/sdk/auth/socialAccounts/vkId/repository/VkIdRepository;", "(Landroid/content/Context;Lru/yoomoney/sdk/auth/socialAccounts/vkId/repository/VkIdRepository;)V", "execute", InterfaceC14040f.b.COMMAND, "(Lru/yoomoney/sdk/auth/socialAccounts/vkId/commands/InitVkSdkCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class InitVkSdkCommandExecutor<ACTION> implements CommandExecutor<ACTION, InitVkSdkCommand<ACTION>> {

    @NotNull
    private final Context context;

    @NotNull
    private final VkIdRepository vkIdRepository;

    public InitVkSdkCommandExecutor(@NotNull Context context, @NotNull VkIdRepository vkIdRepository) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(vkIdRepository, "vkIdRepository");
        this.context = context;
        this.vkIdRepository = vkIdRepository;
    }

    @Override // ru.yoomoney.sdk.auth.socialAccounts.vkId.commands.CommandExecutor
    @Nullable
    public Object execute(@NotNull InitVkSdkCommand<ACTION> initVkSdkCommand, @NotNull Continuation<? super ACTION> continuation) throws PackageManager.NameNotFoundException {
        String clientSecretKey = this.vkIdRepository.getClientSecretKey();
        if (clientSecretKey == null) {
            return initVkSdkCommand.getTransform().invoke(new Result.Fail(new TechnicalFailure(null, 1, null)));
        }
        VkClientAuthLibConfig.AuthModelData authModelData = new VkClientAuthLibConfig.AuthModelData(clientSecretKey, VkClientLibverifyInfo.Companion.disabled(), true, false, false, 24, (DefaultConstructorMarker) null);
        Context context = this.context;
        String string = context.getString(context.getApplicationInfo().labelRes);
        Intrinsics.m151743i(string, "context.getString(contex…applicationInfo.labelRes)");
        Drawable drawable = ContextCompat.getDrawable(this.context, C26106R.mipmap.ic_launcher);
        if (drawable == null) {
            return initVkSdkCommand.getTransform().invoke(new Result.Fail(new TechnicalFailure(null, 1, null)));
        }
        VkClientUiInfo vkClientUiInfo = new VkClientUiInfo(drawable, string);
        PackageInfo packageInfo = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0);
        String str = packageInfo != null ? packageInfo.versionName : null;
        return initVkSdkCommand.getTransform().invoke(new Result.Success(new VkIdSdkParameters(authModelData, vkClientUiInfo, new SuperappConfig.AppInfo(string, String.valueOf(VK.getAppId(this.context)), str == null ? "" : str, (String) null, (String) null, 24, (DefaultConstructorMarker) null))));
    }
}
