### Reactive stream 
    - Mono
        Mono will emit the 0 or 1 record is record is ther it will retur elseon complete else onError 
    - Flux
        Flux Will return 0,1,n records 

    reactive process \
        publisher
            subscribe(Subscriber)
        subscriber
            request
            cancel
        subscription
            onNext
            onError
            onComplete

Non Blocking 
backPresure 
async 
               
### Mono and flux 
    - Flux is the stream 
    supprt backPressure 
    Async 
    - MOno 
        lightWeightPublisher 

### Reactive prograaming is lazy in nature 
    why reactive programming lazy in nature 
in will not perform any operation unless it will subscribe 

### non blocking IO 
    how nonblocking io work behind the seen 
    outbound queue - send the request to the server 
    inboud queue - while receving the response 

### we should not use the block statement 

### Flux creator and Generator 
    flux create is producting the fluxSink 
    while fluxGenerator is productiing synchronousSink which emit the data infinite unit  close 