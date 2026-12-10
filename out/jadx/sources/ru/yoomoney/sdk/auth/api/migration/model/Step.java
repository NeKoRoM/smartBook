package ru.yoomoney.sdk.auth.api.migration.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/migration/model/Step;", "", "(Ljava/lang/String;I)V", "SET_PHONE", "CONFIRM_PHONE", "SET_PASSWORD", "SET_EMAIL", "CONFIRM_EMAIL", "SET_YANDEX_TOKEN", "ACQUIRE_AUTHORIZATION", "MIGRATION_FAILURE", "MIGRATION_SUCCESS", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public enum Step {
    SET_PHONE,
    CONFIRM_PHONE,
    SET_PASSWORD,
    SET_EMAIL,
    CONFIRM_EMAIL,
    SET_YANDEX_TOKEN,
    ACQUIRE_AUTHORIZATION,
    MIGRATION_FAILURE,
    MIGRATION_SUCCESS
}
