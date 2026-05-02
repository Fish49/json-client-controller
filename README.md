# Json Client Controller
connect to your minecraft instance with a socket client. send json requests to control certain aspects of your game.

## Format
input json commands should be objects. they should have a `"syn"` number, which will be returned along with the response so
you know which command the response is referring to. if no syn number is provided, the response will use syn -1.
input commands should have an `"env"` argument which is either `"client"`, `"serverPlayer"`or `"server"` depending on where
you want the command to be run. some commands are only supported on one environment. if you use `"serverPlayer"`,
provide a `"player"` argument with the username of the player you want the command to apply to. different commands require
different additional arguments.

```json
{
    "syn": 67,
    "env": "serverPlayer",
    "command": "jump",
    "player": "PaiShoFish49"
}
```

responses will have an `"msg"` argument which is either `"success"` or `"error"`. if it is `"error"`, the response will
have an additional `"error"` argument detailing the error. the response will have a `"syn"` argument which is the same
as the `"syn"` argument of the request that the response is related to. if the request is unparsable or does not include
a `"syn"` argument, the response will use syn -1. failure to provide a syn number will not cause an error on its own.
```json
{
    "msg": "success",
    "syn": 67
}
```
```json
{
    "msg": "error",
    "error": "no world",
    "syn": -1
}
```

some commands put other data in the response.