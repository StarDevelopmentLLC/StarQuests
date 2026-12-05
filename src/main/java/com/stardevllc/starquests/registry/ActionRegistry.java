package com.stardevllc.starquests.registry;

import com.stardevllc.registry.HashRegistry;
import com.stardevllc.registry.result.RegisterResult;
import com.stardevllc.starlib.injector.FieldInjector;
import com.stardevllc.starlib.objects.key.Keys;
import com.stardevllc.starquests.actions.QuestAction;
import com.stardevllc.starquests.holder.QuestHolder;

public class ActionRegistry extends HashRegistry<QuestAction<?, ?>> {
    
    private final FieldInjector injector;
    
    public ActionRegistry(FieldInjector injector) {
        super(Keys.of("actions"), "Actions");
        this.injector = injector;
    }
    
    @Override
    public RegisterResult<QuestAction<?, ?>> register(String key, QuestAction<?, ?> object) {
        return super.register(key, injector.inject(object));
    }
    
    public RegisterResult<QuestAction<?, ?>> register(QuestAction<?, ?> action) {
        return register(action.getId(), action);
    }
    
    public <T, H extends QuestHolder<?>> QuestAction<T, H> register(QuestAction.Builder<T, H> builder) {
        QuestAction<T, H> action = builder.build();
        register(action);
        return action;
    }
}
