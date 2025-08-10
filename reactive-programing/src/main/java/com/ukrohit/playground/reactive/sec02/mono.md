### Create the mono object 
    - Mono.just()
    - Mon0.fromSupplier(()-> getSomeMethod)
    - Mono.fromCallable(()->callableMethod)
    - Mono.fromRunnable(()-> log.info(""));

##### What is the difference between monoFromSupplier and fromCallable and FromRunnable 
    callable has the throwable exception but supplier does not has the exception 
    some time we need to perform some operation without incase of failer or returning empty need to use the MonoFromRunnable 

### Mono.defer 
    - this will use where the publisher creation is the time consuming 
