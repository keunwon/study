fun main() {                                         
    val br = System.`in`.bufferedReader()            
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()                    
    var endNum = 1                                   
    var add = 0                                      
    var count = 1

    while (n > endNum) {                             
        ++count                                      
        add += 6                                     
        endNum += add                                
    }

    bw.write(count.toString())

    bw.flush()                                       
    br.close()                                       
    bw.close()                                       
}                                                    