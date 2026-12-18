<%-- 
    Document   : memory2b
    Created on : May 9, 2016, 17:42:00 AM
    Author     : floriano
--%>

<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>


<%@page contentType="text/html" pageEncoding="UTF-8"%>

<html lang="it">
    <head>        
        <meta http-equiv="Content-Type" content="text/html; charset=utf-8">
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <!-- The above 3 meta tags *must* come first in the head; any other head content must come *after* these tags -->
        <meta name="description" content="">
        <meta name="author" content="Floriano Zini">
        <link rel="icon" href="resources/favicon.ico">

        <title>Memoria 2</title>

        <!-- Bootstrap core CSS -->
        <link rel="stylesheet" href="resources/css/bootstrap.min.css">

        <!-- font-awesome -->
        <link rel="stylesheet" href="resources/css/font-awesome.min.css">

        <!-- jQuery library -->
        <script type="text/javascript" src="resources/assets/js/vendor/jquery.min.js"></script>

        <!-- Latest compiled JavaScript -->
        <script type="text/javascript" src="resources/js/bootstrap.min.js"></script>

        <!-- IE10 viewport hack for Surface/desktop Windows 8 bug -->
        <link rel="stylesheet" href="resources/assets/css/ie10-viewport-bug-workaround.css">

        <!-- Custom styles for this template -->
        <link rel="stylesheet" href="resources/jumbotron.css">

        <!--link rel="stylesheet" href="resources/signin.css"-->

        <!-- HTML5 shim and Respond.js for IE8 support of HTML5 elements and media queries -->
        <!--[if lt IE 9]>
          <script src="https://oss.maxcdn.com/html5shiv/3.7.2/html5shiv.min.js"></script>
          <script src="https://oss.maxcdn.com/respond/1.4.2/respond.min.js"></script>
        <![endif]-->

        <script type="text/javascript" src="resources/js/hello.js"></script>
        
        <!-- Latest compiled bootbox -->
        <script type="text/javascript" src="resources/js/bootbox.min.js"></script>        

        <c:if test="${color=='bw'}">
            <style>
                img {
                    -webkit-filter: grayscale(100%); /* Chrome, Safari, Opera */
                    filter: grayscale(100%);
                }
            </style>        
        </c:if>
        <c:if test="${color=='omo'}">
            <style>
                img {
                    -webkit-filter: grayscale(50%); /* Chrome, Safari, Opera */
                    filter: grayscale(50%);
                }
            </style>        
        </c:if>

        <style>
            input[type=checkbox] {
                display: none;
            }

            /* 
            - Style each label that is directly after the input
            - position: relative; will ensure that any position:
              absolute children will position themselves in relation to it
            */
            /*
            input[type=checkbox] + label {
                position: relative;
                //background: url(http://i.stack.imgur.com/ocgp1.jpg) no-repeat;
                height: 50px;
                width: 50px;
                display: block;
                border-radius: 50%;
                transition: box-shadow 0.4s, border 0.4s;
                border: solid 5px #FFF;
                box-shadow: 0 0 1px #FFF; //Soften the jagged edge 
                cursor: pointer;
            }
            */

            /* Provide a border when hovered and when the checkbox before it
            is checked */
            /*
            input[type=checkbox] + label:hover,
            input[type=checkbox]:checked + label {
                border: solid 5px #F00;
                box-shadow: 0 0 1px #F00;
                //Soften the jagged edge 
            }
            */

            /* 
            - Create a pseudo element :after when checked and provide a tick
            - Center the content
            */
            input[type=checkbox]:checked + label:after {
                /*content: '\2714';*/
                content: '';
                /*content is required, though it can be empty - content: '';*/
                height: 1em;
                position: absolute;
                top: 0;
                left: 0;
                bottom: 0;
                right: 0;
                margin: auto;
                color: blueviolet;
                line-height: 1;
                font-size: 8vw;
                text-align: center;
            }
            
            .navbar + .well {
                padding-top: 50px;
            }
            
            label img{
                pointer-events: none;
            }
            
        </style>
    </head>

    <body>
        <div class="container">
            <div class="navbar navbar-fixed-top" style="background-color:white">
                <div id="mem-cnt" class="well well-sm">
                    <div class="row">
                        <div class="col-sm-11">
                            <h3 class="pull-right">Memorizza la posizione delle seguenti parole per</h3>
                        </div>
                        <div class="col-sm-2">
                            <h2 class="pull-right" style="color:red" id="timer"></h2>
                        </div>
                        <div class="col-sm-3">
                            <h3 class="pull-right">secondi</h3>
                        </div>
                        <div class="col-sm-5">
                            <c:if test="${difficulty=='training' && patientid=='-1'}">
                                <a href="patienttraining" class="btn btn-lg btn-warning pull-right" role="button">Interrompi esercizio</a>
                            </c:if>                            
                            <c:if test="${difficulty=='training' && patientid!='-1'}">
                                <a href="patientrehabilitation" class="btn btn-lg btn-warning pull-right" role="button">Interrompi esercizio</a>
                            </c:if>                            
                            <c:if test="${difficulty=='demo'}">
                                <a href="patientdemo" class="btn btn-lg btn-warning pull-right" role="button">Interrompi esercizio</a>
                            </c:if>                            
                            <c:if test="${difficulty!='training' && difficulty!='demo'}">
                                <a href="patientrehabilitation" class="btn btn-lg btn-warning pull-right" role="button">Interrompi esercizio</a>
                            </c:if>                            
                        </div>
                    </div>
                </div>
            </div>
            <!-- c:if test="${distractor=='complex'}" -->
                <!-- c:set var="rand1"><%= (int) (java.lang.Math.random() * 4)%>< /c:set -->
                <!-- div id="exElements" class="well well-sm" style="background: url('resources/images/distractors/complex/${rand1}.gif'); background-size: 100% 100%;" -->
            <!-- /c:if -->
            <!-- c:if test="${distractor=='simple'}" -->
                <!-- c:set var="rand1"><%= (int) (java.lang.Math.random() * 4)%>< /c:set -->
                <!-- div id="exElements" class="well well-sm" style="background: url('resources/images/distractors/simple/${rand1}.gif'); background-size: 100% 100%;" -->
            <!-- /c:if-->
            <c:if test="${distractor=='no'||distractor=='complex'||distractor=='simple'}">
                <div id="exElements" class="well well-sm">
            </c:if>
            <c:set var="nRigheCol" value="${sqrt(nelements)+1}"> </c:set>   
            <c:set var="caso" value="0"></c:set>
            <c:set var="nElemVuoti"   value="0"/>
            <c:set var="maxElemen"  value="${(nRigheCol*nRigheCol)-nelements}"/>
            
            
            <form id="form" role="form">
                   <table>
                        <c:set var="n" value="0"></c:set>
                        
                        <!--c:forEach var="element" items="${exElementList}"-->
                         <c:forEach var="i" begin="1" end="${(nRigheCol*nRigheCol)}">
                            <c:if test="${n%nRigheCol==0}">
                            <tr>
                            </c:if>   
                                  <c:set var="caso" value="<%  (int) (java.lang.Math.random() * 2)%>"/>
                            <c:if test="${caso==0&&nElemVuoti<maxElemen}">
                            <td>  <input type="checkbox" disabled=true" id="i${i}"  onclick="checkAnswer()"/>
                                    <label for="i${i}">
                                        <h3 id="e-i${i}" style="color:red"></h3>
                                    </label>        </td>
                            <c:set var="nElemVuoti" value="${nElemVuoti+1}"/>
                              </c:if>
                            <c:if test="${caso==1||nElemVuoti>=maxElemen}">
                          
                            <td>
                                <div class="checkbox">
                                    <input type="checkbox" disabled=true" id="i${i}" value="${exElementList.get(i-nElemVuoti).id}" onclick="checkAnswer()"/>
                                    <label for="i${i}">
                                        <h3 id="e-i${i}" style="color:red">${exElementList.get(i-nElemVuoti).eldescr}</h3>
                                    </label>                                    
                                </div>
                            </td>
                            </c:if>  
                             <c:if test="n%nRigheCol==0">
                            </tr>
                            </c:if>
                                                                
                        </c:forEach>
                    </table>
                </form>
            </div>
                    
            <div id="target-img" class="hidden">
                <div class="well well-sm">
                    <div class="row">
                        <div class="col-sm-3">
                            <img class="img-responsive" id="target">
                        </div>
                        <div class="col-sm-2">
                            <h3 class="pull-right"><h3> Dov'&egrave;?</h3>
                        </div>
                        <div class="col-sm-8">
                            <h3 class="pull-right"><h3>Clicchi sulla posizione esatta in</h3>
                        </div>
                        <div class="col-sm-1">
                            <h2 class="pull-right" style="color:red"><p id="timer1"></p></h2>
                        </div>
                        <div class="col-sm-3">
                            <h3> secondi </h3>
                        </div>
                        <div class="col-sm-5">
                            <c:if test="${difficulty=='training' && patientid=='-1'}">
                                <a href="patienttraining" class="btn btn-lg btn-warning pull-right" role="button">Interrompi esercizio</a>
                            </c:if>                            
                            <c:if test="${difficulty=='training' && patientid!='-1'}">
                                <a href="patientrehabilitation" class="btn btn-lg btn-warning pull-right" role="button">Interrompi esercizio</a>
                            </c:if>                            
                            <c:if test="${difficulty=='demo'}">
                                <a href="patientdemo" class="btn btn-lg btn-warning pull-right" role="button">Interrompi esercizio</a>
                            </c:if>                            
                            <c:if test="${difficulty!='training' && difficulty!='demo'}">
                                <a href="patientrehabilitation" class="btn btn-lg btn-warning pull-right" role="button">Interrompi esercizio</a>
                            </c:if>                            
                        </div>
                       
       
                        
                        
                        
                        
           
                    </div>
                </div>
            </div>
        
        </div>

        <!-- IE10 viewport hack for Surface/desktop Windows 8 bug -->
        <script src="resources/assets/js/ie10-viewport-bug-workaround.js"></script>

        <script>
            var aaa = setInterval(function () {
                myTimer();
            }, 1000);
            
            var bbb;

            var startTime = new Date().getTime();
            var totalTime =  Math.round(${time} * ${nelements}*${nelements});
             var timeTarget =  Math.round(${time} * ${nelements});
            var startTimer =  timeTarget;
            var startTimerTotal=totalTime;
            var targetTime;
            var targetList=${exElementList};
            var j=0;
            
            var elements = document.getElementById("form").elements;
            var sTime=0;
            var dTime = 0;
            var nCorrect = 0;
            var nWrong = 0;
            var nMissed = 0;
            
            function myTimer() {
                if (startTimer>0) {
                    startTimer--;
                }
                document.getElementById("timer").innerHTML = startTimer;
                 $("#myCarousel").attr('data-interval', '0');
                if (startTimer===0) {
                    clearInterval(aaa);
                    $("#target-img").removeClass('hidden');
                    $("#mem-cnt").addClass('hidden');
                   
                    for (var i = 0, element; element = elements[i]; i++) {
                        $("#e-"+element.id).text("?");
                        //$("#"+element.id).disabled= false; 
                        document.getElementById("i"+i).disabled = false;                
                    }
                    if(sTime===0){
                        console.log("avvio stimolo")
                        sTime = new Date().getTime();//stimul
                    }
                    
                    startTimer = totalTime;
                    bbb = setInterval(function () {
                        myTimer1();
                    }, 1000);

                }
            }
            
            function myTimer1() {
                if (startTimer>0) {
                    startTimer--;
                }
                
                 startTimer2 = timeTarget;
                    ccc = setInterval(function () {
                        myTimer2();
                    }, 1000);
                    $("#myCarousel").attr('data-interval', 'timeTarget');
                
                
                if (startTimer===0) {
                    clearInterval(bbb);
                    clearInterval(ccc);
                    nMissed = nMissed+1;
                    nCorrect = nCorrect+0;
                    nWrong = nWrong+0;
                    var rTime = new Date().getTime();
                    dTime = dTime+(rTime-sTime)/1000;
                    calculateResult();
                }
                
               

            }
            
             function myTimer2() {
                 if(startTimer2===timeTarget)
                     j++;
                if (startTimer2>0) {
                    startTimer2--;
                }
     document.getElementById("timer1").innerHTML = startTimer2;  
     document.getElementById("target").src=${target}[j].url;
     document.getElementById("target").alt=${target}[j].url;
    
     console.log("inserire target "+targetList[j].url);
     console.log("elenco elementi"+${exElementList});
     console.log("elenco elementi con url"+${exElementList}[j]);
     console.log("il mio j"+j);
     
        if (startTimer2===0) {
                   
                    clearInterval(ccc);
                    nMissed = nMissed+1;
                    nCorrect = nCorrect+0;
                    nWrong = nWrong+0;
                    var rTime = new Date().getTime();
                    dTime = dTime+(rTime-sTime)/1000;
                   // calculateResult();
                   startTimer2 = timeTarget; 
                    ccc = setInterval(function () {
                        myTimer2();
                    }, 1000);
                    
                }
    }
            
            
            function checkAnswer() {
                clearInterval(ccc);
                var passed;
                
                var rTime = new Date().getTime();
                dTime = dTime+(rTime-sTime)/1000;
                
                for (var i = 0, element; element = elements[i++]; ) {
                    if (element.type === "checkbox") {
                        if (element.checked) {
                            if(element.value == ${target.id}) {
                                nCorrect = nCorrect+1;
                                
                            }
                            else {
                                
                                nWrong = nWrong+1;
                                nMissed = nMissed+1;
                            }
                        }
                    }
                }
                if(startTime===0)
                calculateResult();
                else{
                
                startTimer2 = timeTarget;
                    ccc = setInterval(function () {
                   
                        myTimer2();
                    }, 1000);
                }
            }
            
            function calculateResult() {
                $.get("getperformance",
                {
                    "exerciseid": ${exerciseid},
                    "patientid": ${patientid},
                    "ptime": dTime,
                    "pcorrect": nCorrect,
                    "pwrong": nWrong,
                    "pmissed": nMissed,
                    "maxtime": Math.round(${time}*${nelements}),
                    "sessid": ${sessid},
                    "difficulty": '${difficulty}',
                    "level": ${level}
                },
                function(data, status){
                    var js=JSON.parse(data);
                    var perf = js.perf;
                    var passed = js.passed;
                    var passedMessage1, passedMessage2='';
                    if(passed) {
                        passedMessage1 = '<b>Posizione corretta</b>';
                        <c:if test="${difficulty!='training'}">
                            passedMessage2 = '<b>Ottimo, esercizio superato!</b>';
                        </c:if>
                    }
                    else {
                        <c:if test="${difficulty!='training'}">
                            passedMessage2 = '<b>Mi spiace, esercizio non superato</b>';
                        </c:if>
                        if(nWrong===1) {
                            passedMessage1 = '<b>Posizione errata</b>';
                        }
                        else {
                            passedMessage1 = '<b>Posizione non individuata<b>';
                        }
                    }
                    bootbox.alert({
                        size:'small',
                        message:'<h4><b>Tempo</b>: ' + Math.floor(dTime) + ' secondi' +
                                '<br>' + passedMessage1 +
                                '<br>' +
                                '<br><b>Prestazione</b>: ' + Math.round(perf*100) + ' %' +                                    
                                '<br>' +
                                '<br>' + passedMessage2 + '</h4>',
                        callback:function() {
                            post('memory2phase3', {
                                difficulty: '${difficulty}',
                                level: '${level}',
                                patientid: '${patientid}',
                                exerciseid: '${exerciseid}',
                                category: '${category}',
                                lastexercisepassed: '${lastexercisepassed}',
                                passed: passed,
                                ntargets: '${ntargets}',
                                nelements: '${nelements}',
                                color: '${color}',
                                distractor: '${distractor}',
                                time: '${time}',
                                pTime: dTime,
                                pCorrect: nCorrect,
                                pMissed: nMissed,
                                pWrong: nWrong,
                                sessid: '${sessid}'
                            }, 'get');
                        }
                    });
                });            
            }
        </script>
        
        <script>
            history.pushState(null, null, document.URL);
            window.addEventListener('popstate', function () {
                history.pushState(null, null, document.URL);
            });
        </script>

    </body>
</html>
